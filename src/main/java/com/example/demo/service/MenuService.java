package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.demo.dto.MenuDTO;
import com.example.demo.repository.MenuRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    // ✅ 전체 메뉴 조회
    public List<MenuDTO> getAllMenus() {
        return menuRepository.getAllMenus();
    }

    // ✅ 랜덤 메뉴 조회 (카드 뽑기 등에서 사용)
    public MenuDTO getRandomMenu() {
        return menuRepository.getRandomMenu();
    }

    // ✅ 알레르기 제외 랜덤 메뉴 조회
    public MenuDTO getRandomSafeMenu(List<String> allergies) {
        List<MenuDTO> allMenus = menuRepository.getAllMenus();
        List<MenuDTO> safeMenus = new ArrayList<>();

        for (MenuDTO menu : allMenus) {
            String allergensRaw = menu.getAllergens();

            if (allergensRaw == null || allergensRaw.isBlank() || allergensRaw.equals("없음")) {
                safeMenus.add(menu);
                continue;
            }

            List<String> allergens = List.of(allergensRaw.split(","));
            boolean isSafe = true;
            if (allergies != null) {
                for (String allergy : allergies) {
                    if (allergens.contains(allergy.trim().toLowerCase())) {
                        isSafe = false;
                        break;
                    }
                }
            }
            if (isSafe) safeMenus.add(menu);
        }

        if (safeMenus.isEmpty()) return null;
        Random rand = new Random();
        return safeMenus.get(rand.nextInt(safeMenus.size()));
    }

    // ✅ 메뉴 추가
    public void save(MenuDTO menuDTO) {
        menuRepository.save(menuDTO);
    }

    // ✅ 메뉴 상세조회
    public MenuDTO detail(Integer id) {
        return menuRepository.findById(id);
    }

    // ✅ 메뉴 수정
    public void update(MenuDTO menuDTO) {
        menuRepository.update(menuDTO);
    }

    // ✅ 메뉴 삭제
    public void delete(Integer id) {
        menuRepository.delete(id);
    }

    // ✅ 카테고리 기준 메뉴 조회
    public List<MenuDTO> getMenusByCategory(String category) {
        return menuRepository.getMenuByCategory(category);
    }

    // ✅ 전체 카테고리 목록 조회
    public List<String> getCategories() {
        return menuRepository.getCategories();
    }

    // ✅ 설문 보기 항목 → DB 필드 매핑
    public List<MenuDTO> getMenusBySurveyChoice(String choice) {
        switch (choice) {
            case "국물 요리" -> {
                return menuRepository.getMenusByType("soup");
            }
            case "메인 요리(국물 제외)" -> {
                return menuRepository.getMenusByType("rice");
            }
            case "저칼로리" -> {
                return menuRepository.getMenusByCalorieLevel("low");
            }
            case "중간칼로리" -> {
                return menuRepository.getMenusByCalorieLevel("medium");
            }
            case "고칼로리" -> {
                return menuRepository.getMenusByCalorieLevel("high");
            }
            case "빠른 요리" -> {
                return menuRepository.getMenusBySpeed("fast");
            }
            case "느긋한 요리" -> {
                return menuRepository.getMenusBySpeed("slow");
            }
            case "저렴한 메뉴" -> {
                return menuRepository.getMenusByPriceLevel("cheap");
            }
            case "프리미엄 메뉴" -> {
                return menuRepository.getMenusByPriceLevel("premium");
            }
            case "매운 메뉴" -> {
                return menuRepository.getMenusBySpiciness("spicy");
            }
            case "달콤한 메뉴" -> {
                return menuRepository.getMenusBySpiciness("sweet");
            }
            case "담백한 메뉴" -> {
                return menuRepository.getMenusBySpiciness("clean");
            }
            case "혼밥하기 좋은 메뉴" -> {
                return menuRepository.getMenusByDiningStyle("solo");
            }
            case "여럿이 나눠 먹기 좋은 메뉴" -> {
                return menuRepository.getMenusByDiningStyle("group");
            }
            case "기분 전환이 되는 메뉴" -> {
                return menuRepository.getMenusByEmotionalIntent("refresh");
            }
            case "몸을 회복시켜주는 메뉴" -> {
                return menuRepository.getMenusByEmotionalIntent("recovery");
            }
            default -> {
                return new ArrayList<>();
            }
        }
    }
}