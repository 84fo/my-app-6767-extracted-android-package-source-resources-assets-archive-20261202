package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.Calendar;
import java.util.Locale;
import p217jc.C6839h;
import p217jc.C6840i;

/* JADX INFO: renamed from: com.google.android.material.datepicker.h */
/* JADX INFO: loaded from: classes2.dex */
public class C2660h extends BaseAdapter {

    /* JADX INFO: renamed from: d */
    public static final int f10125d = 4;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Calendar f10126a;

    /* JADX INFO: renamed from: b */
    public final int f10127b;

    /* JADX INFO: renamed from: c */
    public final int f10128c;

    public C2660h() {
        Calendar calendarM13087i = C2673u.m13087i();
        this.f10126a = calendarM13087i;
        this.f10127b = calendarM13087i.getMaximum(7);
        this.f10128c = calendarM13087i.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i10) {
        if (i10 >= this.f10127b) {
            return null;
        }
        return Integer.valueOf(m12986b(i10));
    }

    /* JADX INFO: renamed from: b */
    public final int m12986b(int i10) {
        int i11 = i10 + this.f10128c;
        int i12 = this.f10127b;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f10127b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i10, View view, @NonNull ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(C6839h.f26489o, viewGroup, false);
        }
        this.f10126a.set(7, m12986b(i10));
        textView.setText(this.f10126a.getDisplayName(7, f10125d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(C6840i.f26509l), this.f10126a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C2660h(int i10) {
        Calendar calendarM13087i = C2673u.m13087i();
        this.f10126a = calendarM13087i;
        this.f10127b = calendarM13087i.getMaximum(7);
        this.f10128c = i10;
    }
}
