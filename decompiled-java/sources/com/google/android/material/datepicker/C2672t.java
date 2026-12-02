package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.t */
/* JADX INFO: loaded from: classes2.dex */
public class C2672t {

    /* JADX INFO: renamed from: c */
    public static final C2672t f10239c = new C2672t(null, null);

    /* JADX INFO: renamed from: a */
    public final Long f10240a;

    /* JADX INFO: renamed from: b */
    public final TimeZone f10241b;

    public C2672t(Long l10, TimeZone timeZone) {
        this.f10240a = l10;
        this.f10241b = timeZone;
    }

    /* JADX INFO: renamed from: c */
    public static C2672t m13076c() {
        return f10239c;
    }

    /* JADX INFO: renamed from: a */
    public Calendar m13077a() {
        return m13078b(this.f10241b);
    }

    /* JADX INFO: renamed from: b */
    public Calendar m13078b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l10 = this.f10240a;
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        return calendar;
    }
}
