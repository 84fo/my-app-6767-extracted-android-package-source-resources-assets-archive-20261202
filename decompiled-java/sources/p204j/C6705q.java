package p204j;

import java.util.LinkedHashSet;
import java.util.Locale;
import p467u2.C11587j;

/* JADX INFO: renamed from: j.q */
/* JADX INFO: loaded from: classes.dex */
public final class C6705q {
    /* JADX INFO: renamed from: a */
    public static C11587j m28483a(C11587j c11587j, C11587j c11587j2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < c11587j.m44995f() + c11587j2.m44995f()) {
            Locale localeM44993c = i10 < c11587j.m44995f() ? c11587j.m44993c(i10) : c11587j2.m44993c(i10 - c11587j.m44995f());
            if (localeM44993c != null) {
                linkedHashSet.add(localeM44993c);
            }
            i10++;
        }
        return C11587j.m44989a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: renamed from: b */
    public static C11587j m28484b(C11587j c11587j, C11587j c11587j2) {
        return (c11587j == null || c11587j.m44994e()) ? C11587j.m44991d() : m28483a(c11587j, c11587j2);
    }
}
