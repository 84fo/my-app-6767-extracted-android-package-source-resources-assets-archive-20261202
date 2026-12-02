package p492v;

import android.os.Bundle;

/* JADX INFO: renamed from: v.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11950a {

    /* JADX INFO: renamed from: a */
    public final Integer f43865a;

    /* JADX INFO: renamed from: b */
    public final Integer f43866b;

    /* JADX INFO: renamed from: c */
    public final Integer f43867c;

    /* JADX INFO: renamed from: v.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f43868a;

        /* JADX INFO: renamed from: b */
        public Integer f43869b;

        /* JADX INFO: renamed from: c */
        public Integer f43870c;

        /* JADX INFO: renamed from: a */
        public C11950a m46352a() {
            return new C11950a(this.f43868a, this.f43869b, this.f43870c);
        }
    }

    /* JADX INFO: renamed from: a */
    public Bundle m46351a() {
        Bundle bundle = new Bundle();
        Integer num = this.f43865a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f43866b;
        if (num2 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f43867c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num3.intValue());
        }
        return bundle;
    }

    public C11950a(Integer num, Integer num2, Integer num3) {
        this.f43865a = num;
        this.f43866b = num2;
        this.f43867c = num3;
    }
}
