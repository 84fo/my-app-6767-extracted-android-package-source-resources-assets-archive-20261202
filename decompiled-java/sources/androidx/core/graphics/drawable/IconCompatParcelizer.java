package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import p409r5.AbstractC10587a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC10587a abstractC10587a) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f2008a = abstractC10587a.m41904p(iconCompat.f2008a, 1);
        iconCompat.f2010c = abstractC10587a.m41898j(iconCompat.f2010c, 2);
        iconCompat.f2011d = abstractC10587a.m41906r(iconCompat.f2011d, 3);
        iconCompat.f2012e = abstractC10587a.m41904p(iconCompat.f2012e, 4);
        iconCompat.f2013f = abstractC10587a.m41904p(iconCompat.f2013f, 5);
        iconCompat.f2014g = (ColorStateList) abstractC10587a.m41906r(iconCompat.f2014g, 6);
        iconCompat.f2016i = abstractC10587a.m41908t(iconCompat.f2016i, 7);
        iconCompat.f2017j = abstractC10587a.m41908t(iconCompat.f2017j, 8);
        iconCompat.m1941l();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC10587a abstractC10587a) {
        abstractC10587a.m41912x(true, true);
        iconCompat.m1942m(abstractC10587a.m41894f());
        int i10 = iconCompat.f2008a;
        if (-1 != i10) {
            abstractC10587a.m41880F(i10, 1);
        }
        byte[] bArr = iconCompat.f2010c;
        if (bArr != null) {
            abstractC10587a.m41876B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f2011d;
        if (parcelable != null) {
            abstractC10587a.m41882H(parcelable, 3);
        }
        int i11 = iconCompat.f2012e;
        if (i11 != 0) {
            abstractC10587a.m41880F(i11, 4);
        }
        int i12 = iconCompat.f2013f;
        if (i12 != 0) {
            abstractC10587a.m41880F(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f2014g;
        if (colorStateList != null) {
            abstractC10587a.m41882H(colorStateList, 6);
        }
        String str = iconCompat.f2016i;
        if (str != null) {
            abstractC10587a.m41884J(str, 7);
        }
        String str2 = iconCompat.f2017j;
        if (str2 != null) {
            abstractC10587a.m41884J(str2, 8);
        }
    }
}
