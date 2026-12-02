package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC2205u9;
import com.google.android.gms.internal.measurement.AbstractC2223v9;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2223v9<MessageType extends AbstractC2223v9<MessageType, BuilderType>, BuilderType extends AbstractC2205u9<MessageType, BuilderType>> implements InterfaceC2172sc {
    protected int zza = 0;

    /* JADX INFO: renamed from: h */
    public static void m11294h(Iterable iterable, List list) {
        AbstractC2205u9.m11250p(iterable, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2172sc
    /* JADX INFO: renamed from: b */
    public final AbstractC2043la mo11195b() {
        try {
            int iMo10776a = mo10776a();
            AbstractC2043la abstractC2043la = AbstractC2043la.f8558b;
            byte[] bArr = new byte[iMo10776a];
            Logger logger = AbstractC2134qa.f8835b;
            C2098oa c2098oa = new C2098oa(bArr, 0, iMo10776a);
            mo10777c(c2098oa);
            return C1987ia.m10672a(c2098oa, bArr);
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m11295d() {
        try {
            int iMo10776a = mo10776a();
            byte[] bArr = new byte[iMo10776a];
            Logger logger = AbstractC2134qa.f8835b;
            C2098oa c2098oa = new C2098oa(bArr, 0, iMo10776a);
            mo10777c(c2098oa);
            c2098oa.m11105e();
            return bArr;
        } catch (IOException e10) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 72);
            sb2.append("Serializing ");
            sb2.append(name);
            sb2.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public int mo10779g(InterfaceC1895dd interfaceC1895dd) {
        throw null;
    }
}
