package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.unique_view_of_pages;

import java.util.HashSet;
import java.util.Set;

public class PagesView {

    private Set<String> pages = new HashSet<>();
    private int totalViews = 0;

    public void addPageView(String pageView) {
        if(pageView == null) return;
        pages.add(pageView);
        totalViews++;
    }

    public int getUniquePagesViews() {
        return pages.size();
    }

    public int getTotalViews() {
        return totalViews;
    }
}

class PagesViewDemo {
    public static void main(String[] args) {
        PagesView pagesView = new PagesView();
        pagesView.addPageView("page_1");
        pagesView.addPageView("page_2");
        pagesView.addPageView("page_1");
        pagesView.addPageView("page_3");
        pagesView.addPageView("page_1");
        pagesView.addPageView(null);
        System.out.println(pagesView.getUniquePagesViews());
        System.out.println(pagesView.getTotalViews());
    }
}