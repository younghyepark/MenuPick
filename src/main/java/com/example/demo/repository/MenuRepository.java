package com.example.demo.repository;

import java.util.List;
import java.util.Random;

import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.MenuDTO;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class MenuRepository {

    private final SqlSessionTemplate sql;

    // ✅ 전체 메뉴 조회
    public List<MenuDTO> getAllMenus() {
        return sql.selectList("Menu.getAllMenus");
    }

    // ✅ 랜덤 메뉴 조회
    public MenuDTO getRandomMenu() {
        List<MenuDTO> menus = getAllMenus();
        if (menus.isEmpty()) return null;
        Random rand = new Random();
        return menus.get(rand.nextInt(menus.size()));
    }

    // ✅ 메뉴 저장
    public void save(MenuDTO menuDTO) {
        sql.insert("Menu.save", menuDTO);
    }

    // ✅ 메뉴 상세조회
    public MenuDTO findById(int id) {
        return sql.selectOne("Menu.detail", id);
    }

    // ✅ 메뉴 수정
    public void update(MenuDTO menuDTO) {
        sql.update("Menu.update", menuDTO);
    }

    // ✅ 메뉴 삭제
    public void delete(Integer id) {
        sql.delete("Menu.delete", id);
    }

    // ✅ 카테고리별 메뉴 조회
    public List<MenuDTO> getMenuByCategory(String category) {
        return sql.selectList("Menu.getMenuByCategory", category);
    }

    // ✅ 전체 카테고리 목록 조회
    public List<String> getCategories() {
        return sql.selectList("Menu.getCategories");
    }

    // ✅ 설문 기준 필터링
    public List<MenuDTO> getMenusByType(String type) {
        return sql.selectList("Menu.getMenusByType", type);
    }

    public List<MenuDTO> getMenusByCalorieLevel(String level) {
        return sql.selectList("Menu.getMenusByCalorieLevel", level);
    }

    public List<MenuDTO> getMenusBySpeed(String speed) {
        return sql.selectList("Menu.getMenusBySpeed", speed);
    }

    public List<MenuDTO> getMenusByPriceLevel(String level) {
        return sql.selectList("Menu.getMenusByPriceLevel", level);
    }

    public List<MenuDTO> getMenusBySpiciness(String taste) {
        return sql.selectList("Menu.getMenusBySpiciness", taste);
    }

    public List<MenuDTO> getMenusByDiningStyle(String style) {
        return sql.selectList("Menu.getMenusByDiningStyle", style);
    }

    public List<MenuDTO> getMenusByEmotionalIntent(String intent) {
        return sql.selectList("Menu.getMenusByEmotionalIntent", intent);
    }
}