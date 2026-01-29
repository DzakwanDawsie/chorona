package com.insidedream.chorona.util;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.insidedream.chorona.R;

public class ActionBar {
    private AppCompatActivity activity;
    private Toolbar toolbar;
    private Context context;

    public ActionBar(AppCompatActivity target,Toolbar toolbar) {
        this.activity = target;
        this.context = target;
        this.toolbar = toolbar;
    }

    public void show(boolean title, boolean previous){
        activity.setSupportActionBar(toolbar);
        activity.getSupportActionBar().setDisplayShowTitleEnabled(title);
        activity.getSupportActionBar().setDisplayHomeAsUpEnabled(previous);
    }

    public void setTitle(String title, int color){
        Spannable text = new SpannableString(title);
        text.setSpan(new ForegroundColorSpan(activity.getResources().getColor(color)),0,text.length(),Spannable.SPAN_INCLUSIVE_INCLUSIVE);
        text.setSpan(new AbsoluteSizeSpan(activity.getResources().getDimensionPixelSize(R.dimen.title_size)),0,text.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);
        text.setSpan(new StyleSpan(Typeface.BOLD),0,text.length(),Spanned.SPAN_INCLUSIVE_INCLUSIVE);
        activity.getSupportActionBar().setTitle(text);
    }

    public void setBackground(int background){
        activity.getSupportActionBar().setBackgroundDrawable(new ColorDrawable(context.getColor(background)));
    }
}
