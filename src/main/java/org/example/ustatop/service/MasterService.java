package org.example.ustatop.service;

import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.MasterRequestDto;
import org.example.ustatop.entity.Category;
import org.example.ustatop.entity.Master;
import org.example.ustatop.entity.User;
import org.example.ustatop.repository.CategoryRepository;
import org.example.ustatop.repository.MasterRepository;
import org.example.ustatop.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MasterService {

    private final MasterRepository masterRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public String saveOrUpdate(String username, MasterRequestDto dto) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Foydalanuvchi topilmadi!"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Kategoriya topilmadi!"));

        Optional<Master> optionalMaster = masterRepository.findById(user.getId());
        Master master = optionalMaster.orElse(new Master());

        master.setUser(user);
        master.setCategory(category);
        master.setExperienceYears(dto.getExperienceYears());
        master.setAbout(dto.getAbout());
        master.setPrice(dto.getPrice());

        masterRepository.save(master);
        return "Usta profili muvaffaqiyatli saqlandi!";
    }

    public List<Master> getAllMasters() {
        return masterRepository.findAll();
    }
}