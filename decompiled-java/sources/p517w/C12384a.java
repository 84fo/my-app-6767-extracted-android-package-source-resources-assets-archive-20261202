package p517w;

import android.os.Bundle;

/* JADX INFO: renamed from: w.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12384a {

    /* JADX INFO: renamed from: a */
    public final Integer f45501a;

    /* JADX INFO: renamed from: b */
    public final Integer f45502b;

    /* JADX INFO: renamed from: c */
    public final Integer f45503c;

    /* JADX INFO: renamed from: d */
    public final Integer f45504d;

    /* JADX INFO: renamed from: w.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Integer f45505a;

        /* JADX INFO: renamed from: b */
        public Integer f45506b;

        /* JADX INFO: renamed from: c */
        public Integer f45507c;

        /* JADX INFO: renamed from: d */
        public Integer f45508d;

        /* JADX INFO: renamed from: a */
        public C12384a m47796a() {
            return new C12384a(this.f45505a, this.f45506b, this.f45507c, this.f45508d);
        }
    }

    public C12384a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f45501a = num;
        this.f45502b = num2;
        this.f45503c = num3;
        this.f45504d = num4;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m47795a() {
        Bundle bundle = new Bundle();
        Integer num = this.f45501a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f45502b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f45503c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f45504d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
