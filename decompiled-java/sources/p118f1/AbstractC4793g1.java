package p118f1;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p144g0.C5572v2;
import p297n0.C8526p1;
import p297n0.InterfaceC8443a3;

/* JADX INFO: renamed from: f1.g1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4793g1 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC4793g1 f19193a = m22712d(0, a.INACTIVE);

    /* JADX INFO: renamed from: b */
    public static final Set<Integer> f19194b = Collections.unmodifiableSet(new HashSet(Arrays.asList(0, -1)));

    /* JADX INFO: renamed from: c */
    public static final InterfaceC8443a3<AbstractC4793g1> f19195c = C8526p1.m35085f(m22712d(0, a.ACTIVE));

    /* JADX INFO: renamed from: f1.g1$a */
    public enum a {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC4793g1 m22712d(int i10, a aVar) {
        return new C4809m(i10, aVar, null);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC4793g1 m22713e(int i10, a aVar, C5572v2.h hVar) {
        return new C4809m(i10, aVar, hVar);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo22714a();

    /* JADX INFO: renamed from: b */
    public abstract C5572v2.h mo22715b();

    /* JADX INFO: renamed from: c */
    public abstract a mo22716c();
}
