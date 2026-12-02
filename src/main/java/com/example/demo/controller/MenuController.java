package com.example.demo.controller;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.MenuDTO;
import com.example.demo.service.MenuService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    // ✅ 홈 페이지: 요일별 설문 질문 및 보기 항목 제공
    @GetMapping("/")
    public String index(Model model) {
        DayOfWeek today = LocalDate.now().getDayOfWeek();

        String question = "";
        List<String> options = new ArrayList<>();

        switch (today) {
            case MONDAY -> {
                question = "오늘은 어떤 종류의 요리가 더 당기세요?";
                options = List.of("국물 요리", "메인 요리(국물 제외)");
            }
            case TUESDAY -> {
                question = "오늘 식사에서 원하는 칼로리 수준은?";
                options = List.of("저칼로리", "중간칼로리", "고칼로리");
            }
            case WEDNESDAY -> {
                question = "오늘은 어떤 속도로 먹고 싶나요?";
                options = List.of("빠른 요리", "느긋한 요리");
            }
            case THURSDAY -> {
                question = "오늘은 어떤 가격대가 좋아요?";
                options = List.of("저렴한 메뉴", "프리미엄 메뉴");
            }
            case FRIDAY -> {
                question = "오늘은 어떤 맛이 끌리나요?";
                options = List.of("매운 메뉴", "달콤한 메뉴", "담백한 메뉴");
            }
            case SATURDAY -> {
                question = "오늘은 어떤 분위기의 식사가 좋으세요?";
                options = List.of("혼밥하기 좋은 메뉴", "여럿이 나눠 먹기 좋은 메뉴");
            }
            case SUNDAY -> {
                question = "오늘은 어떤 목적의 식사가 필요하세요?";
                options = List.of("기분 전환이 되는 메뉴", "몸을 회복시켜주는 메뉴");
            }
        }

        model.addAttribute("question", question);
        model.addAttribute("options", options);

        return "index";
    }

    // ✅ 설문 결과 페이지
    @GetMapping("/result")
    public String result(@RequestParam("choice") String choice, Model model) {
        List<MenuDTO> filteredMenus = menuService.getMenusBySurveyChoice(choice);
        model.addAttribute("selectedChoice", choice);
        model.addAttribute("filteredMenus", filteredMenus);
        return "surveyResult";
    }

    // ✅ 랜덤 추천: 알레르기 + 카테고리 제외 → JSON 반환
    @GetMapping("/recommend/random")
    @ResponseBody
    public MenuDTO recommendRandom(
            @RequestParam(value = "allergy", required = false) List<String> allergies,
            @RequestParam(value = "category", required = false) String category) {

        List<MenuDTO> allMenus = (category == null || category.isBlank())
                ? menuService.getAllMenus()
                : menuService.getMenusByCategory(category);

        List<MenuDTO> safeMenus = filterSafeMenus(allMenus, allergies);

        if (!safeMenus.isEmpty()) {
            Random random = new Random();
            return safeMenus.get(random.nextInt(safeMenus.size()));
        }
        return null;
    }

    // ✅ 카드 뽑기 추천: 알레르기 + 카테고리 제외 → JSON 반환
    @GetMapping("/recommend/card")
    @ResponseBody
    public MenuDTO recommendCard(@RequestParam("card") int cardNumber,
                                 @RequestParam(value = "allergy", required = false) List<String> allergies,
                                 @RequestParam(value = "category", required = false) String category) {

        List<MenuDTO> allMenus = (category == null || category.isBlank())
                ? menuService.getAllMenus()
                : menuService.getMenusByCategory(category);

        List<MenuDTO> safeMenus = filterSafeMenus(allMenus, allergies);

        if (!safeMenus.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(safeMenus.size());
            return safeMenus.get(randomIndex);
        }

        return null;
    }

    // ✅ 공통 알레르기 필터링 메서드
    private List<MenuDTO> filterSafeMenus(List<MenuDTO> allMenus, List<String> allergies) {
        List<MenuDTO> safeMenus = new ArrayList<>();

        for (MenuDTO menu : allMenus) {
            String allergensRaw = menu.getAllergens();

            if (allergensRaw == null || allergensRaw.isBlank() || allergensRaw.equals("없음")) {
                safeMenus.add(menu);
                continue;
            }

            List<String> allergens = Arrays.stream(allergensRaw.split(","))
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .toList();

            boolean isSafe = true;
            if (allergies != null) {
                for (String allergy : allergies) {
                    if (allergens.contains(allergy.trim().toLowerCase())) {
                        isSafe = false;
                        break;
                    }
                }
            }
            if (isSafe) {
                safeMenus.add(menu);
            }
        }
        return safeMenus;
    }

    // ✅ 전체 메뉴 목록 페이지
    @GetMapping("/allMenu")
    public String getAllMenus(Model model) {
        List<MenuDTO> menuList = menuService.getAllMenus();
        model.addAttribute("menuList", menuList);
        return "allMenu";
    }

    // ✅ 카테고리 목록 페이지
    @GetMapping("/category")
    public String showCategoryList(Model model) {
        model.addAttribute("categories", menuService.getCategories());
        return "categoryList";
    }

    // ✅ 카테고리별 메뉴 목록 페이지
    @GetMapping("/category/{category}")
    public String getByCategory(@PathVariable("category") String category, Model model) {
        model.addAttribute("menus", menuService.getMenusByCategory(category));
        model.addAttribute("category", category);
        return "categoryMenu";
    }

    // ✅ 메뉴 상세 페이지
    @GetMapping("/menu/{id}")
    public String menuDetail(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("menu", menuService.detail(id));
        return "menuDetail";
    }

    // ✅ 메뉴 추가 폼 페이지
    @GetMapping("/addMenu")
    public String addMenu(Model model) {
        model.addAttribute("categories", menuService.getCategories());
        return "addMenu";
    }

    // ✅ 메뉴 등록 처리
    @PostMapping("/addMenu")
    public String save(@RequestParam(value = "allergenOptions", required = false) List<String> allergens,
                       MenuDTO menuDTO, Model model) {

        if (menuDTO.getName() == null || menuDTO.getName().trim().isEmpty()) {
            model.addAttribute("error", "메뉴 이름을 입력해주세요.");
            model.addAttribute("categories", menuService.getCategories());
            return "addMenu";
        }

        if (allergens == null || allergens.isEmpty()) {
            allergens = List.of("없음");
        }

        menuDTO.setAllergens(String.join(",", allergens));
        menuService.save(menuDTO);

        return "redirect:/allMenu";
    }

    // ✅ 메뉴 수정 폼 페이지
    @GetMapping("/menu/update/{id}")
    public String goUpdate(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("menu", menuService.detail(id));
        model.addAttribute("categories", menuService.getCategories());
        return "updateMenu";
    }

    // ✅ 메뉴 수정 처리
    @PostMapping("/menu/update/{id}")
    public String goUpdatePost(@RequestParam(value = "allergenOptions", required = false) List<String> allergens,
                               MenuDTO menuDTO, Model model) {

        if (allergens == null || allergens.isEmpty()) {
            menuDTO.setAllergens("");
        } else {
            menuDTO.setAllergens(String.join(",", allergens));
        }

        menuService.update(menuDTO);

        model.addAttribute("menu", menuService.detail(menuDTO.getId()));
        return "menuDetail";
    }

    // ✅ 메뉴 삭제 처리
    @GetMapping("/menu/delete/{id}")
    public String deleteMenu(@PathVariable("id") Integer id) {
        menuService.delete(id);
        return "redirect:/allMenu";
    }
}