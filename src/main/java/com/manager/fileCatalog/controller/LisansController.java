package com.manager.fileCatalog.controller;

import com.manager.fileCatalog.model.Lisans;
import com.manager.fileCatalog.repository.LisansRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.PathVariable; // Bu importu ekleyin

import java.io.File;
import java.time.LocalDate;
import java.util.List;

@Controller
public class LisansController {

    @Autowired
    private LisansRepository lisansRepository;

    // Lisans ekleme sayfası
    @GetMapping("/lisans-ekle")
    public String lisansEkleSayfasi() {
        return "lisans-ekle";
    }

    // Lisans ekleme işlemi
    @PostMapping("/lisans-ekle")
    public String lisansEkle(@RequestParam String lisansAdi,
                             @RequestParam LocalDate baslamaTarihi,
                             @RequestParam LocalDate bitisTarihi,
                             @RequestParam String ilgiliKisi,
                             @RequestParam int lisansAdedi,
                             @RequestParam int siparisNo,
                             @RequestParam double birimFiyat,
                             @RequestParam double toplamFiyat,
                             @RequestParam("file") MultipartFile file) {

        // Yeni Lisans oluştur
        Lisans lisans = new Lisans();
        lisans.setLisansAdi(lisansAdi);
        lisans.setBaslamaTarihi(baslamaTarihi); // Yeni alan
        lisans.setBitisTarihi(bitisTarihi);
        lisans.setIlgiliKisi(ilgiliKisi);
        lisans.setLisansAdedi(lisansAdedi);
        lisans.setSiparisNo(siparisNo); // Yeni alan
        lisans.setBirimFiyat(birimFiyat); // Yeni alan
        lisans.setToplamFiyat(toplamFiyat); // Yeni alan

        // Eğer dosya yüklenmişse, dosyayı kaydet
        if (file != null && !file.isEmpty()) {
            try {
                String directoryPath = "C:/uploads/";
                File directory = new File(directoryPath);
                // Dizin yoksa oluştur
                if (!directory.exists()) {
                    directory.mkdirs();
                }

                // Dosyayı kaydet
                String filePath = directoryPath + file.getOriginalFilename();
                file.transferTo(new File(filePath));
                lisans.setFilePath(file.getOriginalFilename()); // Dosya yolunu lisans nesnesine ekle
            } catch (Exception e) {
                e.printStackTrace();
                return "error"; // Hata metaforu
            }
        }

        // Lisansı veritabanına kaydet
        lisansRepository.save(lisans);
        return "redirect:/lisans-liste";
    }

    // Tüm lisansları listeleme
    @GetMapping("/lisans-liste")
    public String lisansListele(Model model) {
        List<Lisans> lisanslar = lisansRepository.findAll();
        model.addAttribute("lisanslar", lisanslar);
        return "lisans-liste";
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<FileSystemResource> downloadFile(@PathVariable Long id) {
        Lisans lisans = lisansRepository.findById(id).orElse(null);

        if (lisans != null && lisans.getFilePath() != null) {
            String filePath = "/opt/uploads/" + lisans.getFilePath(); // Dosya yolu
            FileSystemResource file = new FileSystemResource(filePath);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM) // Dosya türü
                    .header("Content-Disposition", "attachment; filename=\"" + file.getFilename() + "\"") // İndirme için başlık
                    .body(file);
        } else {
            return ResponseEntity.notFound().build(); // Dosya bulunamazsa
        }
    }
}