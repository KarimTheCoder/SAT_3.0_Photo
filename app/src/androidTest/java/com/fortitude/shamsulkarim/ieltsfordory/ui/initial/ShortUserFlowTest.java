package com.fortitude.shamsulkarim.ieltsfordory.ui.initial;


import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withClassName;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.is;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import androidx.test.espresso.ViewInteraction;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import com.fortitude.shamsulkarim.ieltsfordory.R;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class ShortUserFlowTest {

    public static final int ADVANCE_CARD = R.id.advance_card_home;
    public static final int INTERMEDIATE_CARD = R.id.intermediate_card_home;
    public static final int BEGINNER_CARD = R.id.beginner_card_home;

    @Rule
    public ActivityScenarioRule<SplashScreen> mActivityScenarioRule =
            new ActivityScenarioRule<>(SplashScreen.class);

    @Test
    public void shortUserFlowTest() throws InterruptedException {
        Thread.sleep(2000L);




        clickHomeCard(ADVANCE_CARD);
        clickHomeCard(INTERMEDIATE_CARD);
        clickHomeCard(BEGINNER_CARD);
        clickOnSettingsInStartTrainingToolbar();
        clickBottombar();
        clickOnSettingsInProfileToolbar();
    }

    private static void clickOnSettingsInProfileToolbar() {
        ViewInteraction actionMenuItemView2 = onView(
                allOf(withId(R.id.profile_menu_settings), withContentDescription("Settings"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.profile_toolbar),
                                        1),
                                2),
                        isDisplayed()));
        actionMenuItemView2.perform(click());

        ViewInteraction fancyButton8 = onView(
                allOf(withId(R.id.ns_save)));
        fancyButton8.perform(click());
    }

    private static void clickBottombar() {
        ViewInteraction fancyButton4 = onView(
                allOf(withId(R.id.word_button),
                        childAtPosition(
                                allOf(withId(R.id.bottom_background),
                                        childAtPosition(
                                                withClassName(is("android.widget.RelativeLayout")),
                                                1)),
                                1),
                        isDisplayed()));
        fancyButton4.perform(click());

        ViewInteraction fancyButton5 = onView(
                allOf(withId(R.id.learned_button),
                        childAtPosition(
                                allOf(withId(R.id.bottom_background),
                                        childAtPosition(
                                                withClassName(is("android.widget.RelativeLayout")),
                                                1)),
                                2),
                        isDisplayed()));
        fancyButton5.perform(click());

        ViewInteraction fancyButton6 = onView(
                allOf(withId(R.id.favorite_button),
                        childAtPosition(
                                allOf(withId(R.id.bottom_background),
                                        childAtPosition(
                                                withClassName(is("android.widget.RelativeLayout")),
                                                1)),
                                3),
                        isDisplayed()));
        fancyButton6.perform(click());

        ViewInteraction fancyButton7 = onView(
                allOf(withId(R.id.profile_button),
                        childAtPosition(
                                allOf(withId(R.id.bottom_background),
                                        childAtPosition(
                                                withClassName(is("android.widget.RelativeLayout")),
                                                1)),
                                4),
                        isDisplayed()));
        fancyButton7.perform(click());
    }
    private static void clickOnSettingsInStartTrainingToolbar() {
        ViewInteraction cardView4 = onView(
                allOf(withId(R.id.beginner_card_home),
                        childAtPosition(
                                childAtPosition(
                                        withClassName(is("androidx.constraintlayout.widget.ConstraintLayout")),
                                        2),
                                2),
                        isDisplayed()));
        cardView4.perform(click());

        ViewInteraction actionMenuItemView = onView(
                allOf(withId(R.id.profile_menu_settings), withContentDescription("Settings"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.start_training_toolbar),
                                        1),
                                0)));
        actionMenuItemView.perform(scrollTo(), click());

        pressBack();

        pressBack();
    }

    private static void clickHomeCard(int card) {
        ViewInteraction cardView = onView(
                allOf(withId(R.id.advance_card_home)));
        cardView.perform(click());

        ViewInteraction fancyButton = onView(
                allOf(withId(R.id.no_word_home)));
        fancyButton.perform(click());

        ViewInteraction floatingActionButton = onView(
                allOf(withId(R.id.train_fab)));

        floatingActionButton.perform(click());

        ViewInteraction appCompatImageView = onView(
                allOf(withId(R.id.image_quality)));

        appCompatImageView.perform(click());

        pressBack();

        ViewInteraction appCompatButton = onView(
                allOf(withId(com.yarolegovich.lovelydialog.R.id.ld_btn_no), withText("Cancel"),
                        childAtPosition(
                                childAtPosition(
                                        withClassName(is("android.widget.LinearLayout")),
                                        2),
                                2),
                        isDisplayed()));
        appCompatButton.perform(click());

        pressBack();

        ViewInteraction appCompatButton2 = onView(
                allOf(withId(com.yarolegovich.lovelydialog.R.id.ld_btn_yes), withText("OK"),
                        childAtPosition(
                                childAtPosition(
                                        withClassName(is("android.widget.LinearLayout")),
                                        2),
                                3),
                        isDisplayed()));
        appCompatButton2.perform(click());
    }

    private static Matcher<View> childAtPosition(
            final Matcher<View> parentMatcher, final int position) {

        return new TypeSafeMatcher<View>() {
            @Override
            public void describeTo(Description description) {
                description.appendText("Child at position " + position + " in parent ");
                parentMatcher.describeTo(description);
            }

            @Override
            public boolean matchesSafely(View view) {
                ViewParent parent = view.getParent();
                return parent instanceof ViewGroup && parentMatcher.matches(parent)
                        && view.equals(((ViewGroup) parent).getChildAt(position));
            }
        };
    }
}
