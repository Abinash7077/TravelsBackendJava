package net.smtravels.service.impl;

import net.smtravels.dto.Requests.UploadData;
import net.smtravels.models.UploadModel;
import net.smtravels.services.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.io.IOException;
import java.util.Map;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

@Service
@Transactional
public class UploadServicesImpl implements UploadService {

    private final Cloudinary cloudinary;

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    public UploadServicesImpl(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override
    public String uploadTravelDetails(UploadData dto, MultipartFile image) {
        try {
            // 1️⃣ Upload image to Cloudinary
            String imageUrl = null;
            if (image != null && !image.isEmpty()) {
                Map<String, Object> uploadResult = cloudinary.uploader().upload(
                        image.getBytes(),
                        ObjectUtils.asMap("folder", "travel")
                );
                imageUrl = (String) uploadResult.get("secure_url");
                System.out.println(image+"image");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return "Null";
    }

}