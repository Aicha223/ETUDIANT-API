package sn.isepat.etudiant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import sn.isepat.etudiant.entity.Etudiant;
import sn.isepat.etudiant.exception.ConflitException;
import sn.isepat.etudiant.exception.EtudiantNotFoundException;
import sn.isepat.etudiant.repository.EtudiantRepository;
import sn.isepat.etudiant.service.EtudiantService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EtudiantServiceTest {

    @Mock
    private EtudiantRepository etudiantRepository;

    private EtudiantService etudiantService;

    private Etudiant moussa;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        etudiantService = new EtudiantService(etudiantRepository);
        moussa = Etudiant.builder()
                .id(1L)
                .matricule("ET002")
                .prenom("samba")
                .nom("diong")
                .email("samba@universite.sn")
                .dateNaissance(LocalDate.of(2001, 4, 15))
                .lieuNaissance("Thiès")
                .nationalite("Sénégalaise")
                .build();
    }

    @Test
    void ajouter_devraitReussir_siMatriculeEtEmailUniques() {
        when(etudiantRepository.existsByMatricule("ET002")).thenReturn(false);
        when(etudiantRepository.existsByEmail("sambaa@universite.sn")).thenReturn(false);
        when(etudiantRepository.save(moussa)).thenReturn(samba);

        Etudiant resultat = etudiantService.ajouter(samba);

        assertEquals("ET002", resultat.getMatricule());
        verify(etudiantRepository).save(samba);
    }

    @Test
    void ajouter_devraitLeverConflit_siMatriculeExisteDeja() {
        when(etudiantRepository.existsByMatricule("ET002")).thenReturn(true);

        assertThrows(ConflitException.class, () -> etudiantService.ajouter(samba));
        verify(etudiantRepository, never()).save(any());
    }

    @Test
    void rechercher_devraitLeverNotFound_siIdInexistant() {
        when(etudiantRepository.findById(100L)).thenReturn(Optional.empty());

        assertThrows(EtudiantNotFoundException.class, () -> etudiantService.rechercher(100L));
    }

}
