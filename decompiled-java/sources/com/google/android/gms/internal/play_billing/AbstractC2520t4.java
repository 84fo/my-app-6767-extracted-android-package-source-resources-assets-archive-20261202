package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.AbstractC2520t4;
import com.google.android.gms.internal.play_billing.C2476p4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2520t4<MessageType extends AbstractC2520t4<MessageType, BuilderType>, BuilderType extends C2476p4<MessageType, BuilderType>> extends AbstractC2332c3<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C2533u6 zzc = C2533u6.m12155c();

    /* JADX INFO: renamed from: i */
    public static void m12117i(Class cls, AbstractC2520t4 abstractC2520t4) {
        abstractC2520t4.m12130h();
        zzb.put(cls, abstractC2520t4);
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC2520t4 m12119n(AbstractC2520t4 abstractC2520t4, byte[] bArr, int i10, int i11, C2366f4 c2366f4) throws C2367f5 {
        if (i11 == 0) {
            return abstractC2520t4;
        }
        AbstractC2520t4 abstractC2520t4M12137u = abstractC2520t4.m12137u();
        try {
            InterfaceC2390h6 interfaceC2390h6M11757b = C2357e6.m11756a().m11757b(abstractC2520t4M12137u.getClass());
            interfaceC2390h6M11757b.mo11597f(abstractC2520t4M12137u, bArr, 0, i11, new C2365f3(c2366f4));
            interfaceC2390h6M11757b.mo11593b(abstractC2520t4M12137u);
            return abstractC2520t4M12137u;
        } catch (C2367f5 e10) {
            throw e10;
        } catch (C2511s6 e11) {
            throw e11.m12102a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2367f5) {
                throw ((C2367f5) e12.getCause());
            }
            throw new C2367f5(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new C2367f5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m12120o(AbstractC2520t4 abstractC2520t4, boolean z10) {
        byte bByteValue = ((Byte) abstractC2520t4.mo11648p(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo11592a = C2357e6.m11756a().m11757b(abstractC2520t4.getClass()).mo11592a(abstractC2520t4);
        if (z10) {
            abstractC2520t4.mo11648p(2, true != zMo11592a ? null : abstractC2520t4, null);
        }
        return zMo11592a;
    }

    /* JADX INFO: renamed from: t */
    public static AbstractC2520t4 m12121t(Class cls) {
        Map map = zzb;
        AbstractC2520t4 abstractC2520t4 = (AbstractC2520t4) map.get(cls);
        if (abstractC2520t4 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2520t4 = (AbstractC2520t4) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2520t4 != null) {
            return abstractC2520t4;
        }
        AbstractC2520t4 abstractC2520t5 = (AbstractC2520t4) ((AbstractC2520t4) C2314a7.m11624i(cls)).mo11648p(6, null, null);
        if (abstractC2520t5 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC2520t5);
        return abstractC2520t5;
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC2520t4 m12122v(AbstractC2520t4 abstractC2520t4, byte[] bArr) throws C2367f5 {
        int length = bArr.length;
        C2366f4 c2366f4 = C2366f4.f9138b;
        int i10 = C2354e3.f9126a;
        AbstractC2520t4 abstractC2520t4M12119n = m12119n(abstractC2520t4, bArr, 0, length, C2366f4.f9138b);
        if (abstractC2520t4M12119n == null || m12120o(abstractC2520t4M12119n, true)) {
            return abstractC2520t4M12119n;
        }
        throw new C2511s6(abstractC2520t4M12119n).m12102a();
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC2564x4 m12123w() {
        return C2531u4.m12147d();
    }

    /* JADX INFO: renamed from: x */
    public static InterfaceC2575y4 m12124x() {
        return C2368f6.m11782c();
    }

    /* JADX INFO: renamed from: y */
    public static Object m12125y(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: z */
    public static Object m12126z(InterfaceC2565x5 interfaceC2565x5, String str, Object[] objArr) {
        return new C2379g6(interfaceC2565x5, str, objArr);
    }

    /* JADX INFO: renamed from: A */
    public final void m12127A() {
        C2357e6.m11756a().m11757b(getClass()).mo11593b(this);
        m12130h();
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2565x5
    /* JADX INFO: renamed from: a */
    public final void mo12128a(AbstractC2311a4 abstractC2311a4) {
        C2357e6.m11756a().m11757b(getClass()).mo11596e(this, C2322b4.m11655M(abstractC2311a4));
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2332c3
    /* JADX INFO: renamed from: c */
    public final int mo11711c(InterfaceC2390h6 interfaceC2390h6) {
        if (m12132l()) {
            int iZza = interfaceC2390h6.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZza2 = interfaceC2390h6.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iZza2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C2357e6.m11756a().m11757b(getClass()).mo11595d(this, (AbstractC2520t4) obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2576y5
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC2565x5 mo12129f() {
        return (AbstractC2520t4) mo11648p(6, null, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m12130h() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m12132l()) {
            return m12134q();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iM12134q = m12134q();
        this.zza = iM12134q;
        return iM12134q;
    }

    /* JADX INFO: renamed from: j */
    public final void m12131j(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m12132l() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final int m12133m(InterfaceC2390h6 interfaceC2390h6) {
        return C2357e6.m11756a().m11757b(getClass()).zza(this);
    }

    /* JADX INFO: renamed from: p */
    public abstract Object mo11648p(int i10, Object obj, Object obj2);

    /* JADX INFO: renamed from: q */
    public final int m12134q() {
        return C2357e6.m11756a().m11757b(getClass()).zzb(this);
    }

    /* JADX INFO: renamed from: r */
    public final C2476p4 m12135r() {
        return (C2476p4) mo11648p(5, null, null);
    }

    /* JADX INFO: renamed from: s */
    public final C2476p4 m12136s() {
        C2476p4 c2476p4 = (C2476p4) mo11648p(5, null, null);
        c2476p4.m12023i(this);
        return c2476p4;
    }

    public final String toString() {
        return C2587z5.m12238a(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC2520t4 m12137u() {
        return (AbstractC2520t4) mo11648p(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2565x5
    public final int zzn() {
        if (m12132l()) {
            int iM12133m = m12133m(null);
            if (iM12133m >= 0) {
                return iM12133m;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iM12133m);
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iM12133m2 = m12133m(null);
        if (iM12133m2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iM12133m2;
            return iM12133m2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM12133m2);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2576y5
    public final boolean zzo() {
        return m12120o(this, true);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2565x5
    public final /* synthetic */ InterfaceC2554w5 zzw() {
        return (C2476p4) mo11648p(5, null, null);
    }
}
