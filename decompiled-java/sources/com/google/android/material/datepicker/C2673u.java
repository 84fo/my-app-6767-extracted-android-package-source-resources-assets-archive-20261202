package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.u */
/* JADX INFO: loaded from: classes2.dex */
public class C2673u {

    /* JADX INFO: renamed from: a */
    public static AtomicReference<C2672t> f10242a = new AtomicReference<>();

    /* JADX INFO: renamed from: a */
    public static long m13079a(long j10) {
        Calendar calendarM13087i = m13087i();
        calendarM13087i.setTimeInMillis(j10);
        return m13081c(calendarM13087i).getTimeInMillis();
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: b */
    public static DateFormat m13080b(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m13086h());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: c */
    public static Calendar m13081c(Calendar calendar) {
        Calendar calendarM13088j = m13088j(calendar);
        Calendar calendarM13087i = m13087i();
        calendarM13087i.set(calendarM13088j.get(1), calendarM13088j.get(2), calendarM13088j.get(5));
        return calendarM13087i;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: d */
    public static DateFormat m13082d(Locale locale) {
        return m13080b("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: e */
    public static C2672t m13083e() {
        C2672t c2672t = f10242a.get();
        return c2672t == null ? C2672t.m13076c() : c2672t;
    }

    /* JADX INFO: renamed from: f */
    public static TimeZone m13084f() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: g */
    public static Calendar m13085g() {
        Calendar calendarM13077a = m13083e().m13077a();
        calendarM13077a.set(11, 0);
        calendarM13077a.set(12, 0);
        calendarM13077a.set(13, 0);
        calendarM13077a.set(14, 0);
        calendarM13077a.setTimeZone(m13084f());
        return calendarM13077a;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: h */
    public static android.icu.util.TimeZone m13086h() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: i */
    public static Calendar m13087i() {
        return m13088j(null);
    }

    /* JADX INFO: renamed from: j */
    public static Calendar m13088j(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m13084f());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: k */
    public static DateFormat m13089k(Locale locale) {
        return m13080b("yMMMM", locale);
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: l */
    public static DateFormat m13090l(Locale locale) {
        return m13080b("yMMMMEEEEd", locale);
    }
}
