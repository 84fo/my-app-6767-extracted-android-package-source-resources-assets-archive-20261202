package com.google.android.material.datepicker;

import android.content.Context;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p217jc.C6840i;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e */
/* JADX INFO: loaded from: classes2.dex */
public class C2657e {
    /* JADX INFO: renamed from: a */
    public static String m12965a(Context context, long j10, boolean z10, boolean z11, boolean z12) {
        String strM12968d = m12968d(j10);
        if (z10) {
            strM12968d = String.format(context.getString(C6840i.f26514q), strM12968d);
        }
        if (z11) {
            return String.format(context.getString(C6840i.f26513p), strM12968d);
        }
        return z12 ? String.format(context.getString(C6840i.f26510m), strM12968d) : strM12968d;
    }

    /* JADX INFO: renamed from: b */
    public static String m12966b(long j10) {
        return m12967c(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: c */
    public static String m12967c(long j10, Locale locale) {
        return C2673u.m13082d(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: d */
    public static String m12968d(long j10) {
        return m12973i(j10) ? m12966b(j10) : m12971g(j10);
    }

    /* JADX INFO: renamed from: e */
    public static String m12969e(Context context, int i10) {
        return C2673u.m13085g().get(1) == i10 ? String.format(context.getString(C6840i.f26511n), Integer.valueOf(i10)) : String.format(context.getString(C6840i.f26512o), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: f */
    public static String m12970f(long j10) {
        return C2673u.m13089k(Locale.getDefault()).format(new Date(j10));
    }

    /* JADX INFO: renamed from: g */
    public static String m12971g(long j10) {
        return m12972h(j10, Locale.getDefault());
    }

    /* JADX INFO: renamed from: h */
    public static String m12972h(long j10, Locale locale) {
        return C2673u.m13090l(locale).format(new Date(j10));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m12973i(long j10) {
        Calendar calendarM13085g = C2673u.m13085g();
        Calendar calendarM13087i = C2673u.m13087i();
        calendarM13087i.setTimeInMillis(j10);
        return calendarM13085g.get(1) == calendarM13087i.get(1);
    }
}
