package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC2025kb;
import com.google.android.gms.internal.measurement.C1950gb;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.kb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2025kb<MessageType extends AbstractC2025kb<MessageType, BuilderType>, BuilderType extends C1950gb<MessageType, BuilderType>> extends AbstractC2223v9<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected C2137qd zzc = C2137qd.m11107a();

    /* JADX INFO: renamed from: B */
    public static InterfaceC2189tb m10765B(InterfaceC2189tb interfaceC2189tb) {
        int size = interfaceC2189tb.size();
        return interfaceC2189tb.mo10071y(size + size);
    }

    /* JADX INFO: renamed from: D */
    public static final boolean m10767D(AbstractC2025kb abstractC2025kb, boolean z10) {
        byte bByteValue = ((Byte) abstractC2025kb.mo9963E(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo10307a = C1838ad.m10034a().m10035b(abstractC2025kb.getClass()).mo10307a(abstractC2025kb);
        if (z10) {
            abstractC2025kb.mo9963E(2, true != zMo10307a ? null : abstractC2025kb, null);
        }
        return zMo10307a;
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC2025kb m10768s(Class cls) {
        Map map = zzd;
        AbstractC2025kb abstractC2025kb = (AbstractC2025kb) map.get(cls);
        if (abstractC2025kb == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC2025kb = (AbstractC2025kb) map.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC2025kb != null) {
            return abstractC2025kb;
        }
        AbstractC2025kb abstractC2025kb2 = (AbstractC2025kb) ((AbstractC2025kb) C2245wd.m11394h(cls)).mo9963E(6, null, null);
        if (abstractC2025kb2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, abstractC2025kb2);
        return abstractC2025kb2;
    }

    /* JADX INFO: renamed from: t */
    public static void m10769t(Class cls, AbstractC2025kb abstractC2025kb) {
        abstractC2025kb.m10783l();
        zzd.put(cls, abstractC2025kb);
    }

    /* JADX INFO: renamed from: u */
    public static Object m10770u(InterfaceC2172sc interfaceC2172sc, String str, Object[] objArr) {
        return new C1876cd(interfaceC2172sc, str, objArr);
    }

    /* JADX INFO: renamed from: v */
    public static Object m10771v(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: w */
    public static InterfaceC2153rb m10772w() {
        return C2044lb.m10899b();
    }

    /* JADX INFO: renamed from: x */
    public static InterfaceC2171sb m10773x() {
        return C1951gc.m10623b();
    }

    /* JADX INFO: renamed from: y */
    public static InterfaceC2171sb m10774y(InterfaceC2171sb interfaceC2171sb) {
        int size = interfaceC2171sb.size();
        return interfaceC2171sb.mo10071y(size + size);
    }

    /* JADX INFO: renamed from: z */
    public static InterfaceC2189tb m10775z() {
        return C1857bd.m10075b();
    }

    /* JADX INFO: renamed from: E */
    public abstract Object mo9963E(int i10, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC2172sc
    /* JADX INFO: renamed from: a */
    public final int mo10776a() {
        if (m10782k()) {
            int iM10781j = m10781j(null);
            if (iM10781j >= 0) {
                return iM10781j;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM10781j).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iM10781j);
            throw new IllegalStateException(sb2.toString());
        }
        int i10 = this.zzb & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iM10781j2 = m10781j(null);
        if (iM10781j2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iM10781j2;
            return iM10781j2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iM10781j2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iM10781j2);
        throw new IllegalStateException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2172sc
    /* JADX INFO: renamed from: c */
    public final void mo10777c(AbstractC2134qa abstractC2134qa) {
        C1838ad.m10034a().m10035b(getClass()).mo10311e(this, C2152ra.m11154M(abstractC2134qa));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2172sc
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC2154rc mo10778e() {
        return (C1950gb) mo9963E(5, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C1838ad.m10034a().m10035b(getClass()).mo10312f(this, (AbstractC2025kb) obj);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2190tc
    /* JADX INFO: renamed from: f */
    public final boolean mo10613f() {
        return m10767D(this, true);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2223v9
    /* JADX INFO: renamed from: g */
    public final int mo10779g(InterfaceC1895dd interfaceC1895dd) {
        if (m10782k()) {
            int iZze = interfaceC1895dd.zze(this);
            if (iZze >= 0) {
                return iZze;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZze).length() + 42);
            sb2.append("serialized size must be non-negative, was ");
            sb2.append(iZze);
            throw new IllegalStateException(sb2.toString());
        }
        int i10 = this.zzb & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iZze2 = interfaceC1895dd.zze(this);
        if (iZze2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iZze2;
            return iZze2;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(iZze2).length() + 42);
        sb3.append("serialized size must be non-negative, was ");
        sb3.append(iZze2);
        throw new IllegalStateException(sb3.toString());
    }

    public final int hashCode() {
        if (m10782k()) {
            return m10785n();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iM10785n = m10785n();
        this.zza = iM10785n;
        return iM10785n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2190tc
    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceC2172sc mo10780i() {
        return (AbstractC2025kb) mo9963E(6, null, null);
    }

    /* JADX INFO: renamed from: j */
    public final int m10781j(InterfaceC1895dd interfaceC1895dd) {
        return C1838ad.m10034a().m10035b(getClass()).zze(this);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10782k() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m10783l() {
        this.zzb &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC2025kb m10784m() {
        return (AbstractC2025kb) mo9963E(4, null, null);
    }

    /* JADX INFO: renamed from: n */
    public final int m10785n() {
        return C1838ad.m10034a().m10035b(getClass()).zzc(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m10786o() {
        C1838ad.m10034a().m10035b(getClass()).mo10309c(this);
        m10783l();
    }

    /* JADX INFO: renamed from: p */
    public final C1950gb m10787p() {
        return (C1950gb) mo9963E(5, null, null);
    }

    /* JADX INFO: renamed from: q */
    public final C1950gb m10788q() {
        C1950gb c1950gb = (C1950gb) mo9963E(5, null, null);
        c1950gb.m10621x(this);
        return c1950gb;
    }

    /* JADX INFO: renamed from: r */
    public final void m10789r(int i10) {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final String toString() {
        return C2208uc.m11255a(this, super.toString());
    }
}
