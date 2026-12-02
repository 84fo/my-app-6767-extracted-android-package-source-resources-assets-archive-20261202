package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC2025kb;
import com.google.android.gms.internal.measurement.C1950gb;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.gb */
/* JADX INFO: loaded from: classes.dex */
public class C1950gb<MessageType extends AbstractC2025kb<MessageType, BuilderType>, BuilderType extends C1950gb<MessageType, BuilderType>> extends AbstractC2205u9<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a */
    public final AbstractC2025kb f8468a;

    /* JADX INFO: renamed from: b */
    public AbstractC2025kb f8469b;

    public C1950gb(MessageType messagetype) {
        this.f8468a = messagetype;
        if (messagetype.m10782k()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f8469b = messagetype.m10784m();
    }

    /* JADX INFO: renamed from: q */
    public static void m10611q(Object obj, Object obj2) {
        C1838ad.m10034a().m10035b(obj.getClass()).mo10308b(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2190tc
    /* JADX INFO: renamed from: f */
    public final boolean mo10613f() {
        return AbstractC2025kb.m10767D(this.f8469b, false);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2205u9
    /* JADX INFO: renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2205u9 mo10614l(byte[] bArr, int i10, int i11) throws C2243wb {
        C2224va c2224va = C2224va.f8944b;
        C1838ad c1838ad = C1838ad.f8266c;
        m10622y(bArr, 0, i11, C2224va.f8945c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2205u9
    /* JADX INFO: renamed from: o */
    public final /* bridge */ /* synthetic */ AbstractC2205u9 mo10615o(byte[] bArr, int i10, int i11, C2224va c2224va) throws C2243wb {
        m10622y(bArr, 0, i11, c2224va);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final void m10616r() {
        if (this.f8469b.m10782k()) {
            return;
        }
        m10617s();
    }

    /* JADX INFO: renamed from: s */
    public void m10617s() {
        AbstractC2025kb abstractC2025kbM10784m = this.f8468a.m10784m();
        m10611q(abstractC2025kbM10784m, this.f8469b);
        this.f8469b = abstractC2025kbM10784m;
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C1950gb clone() {
        C1950gb c1950gb = (C1950gb) this.f8468a.mo9963E(5, null, null);
        c1950gb.f8469b = mo10612T();
        return c1950gb;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2154rc
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MessageType mo10612T() {
        if (!this.f8469b.m10782k()) {
            return (MessageType) this.f8469b;
        }
        this.f8469b.m10786o();
        return (MessageType) this.f8469b;
    }

    /* JADX INFO: renamed from: v */
    public final MessageType m10620v() {
        MessageType messagetype = (MessageType) mo10612T();
        if (messagetype.mo10613f()) {
            return messagetype;
        }
        throw new C2101od(messagetype);
    }

    /* JADX INFO: renamed from: x */
    public final C1950gb m10621x(AbstractC2025kb abstractC2025kb) {
        if (!this.f8468a.equals(abstractC2025kb)) {
            if (!this.f8469b.m10782k()) {
                m10617s();
            }
            m10611q(this.f8469b, abstractC2025kb);
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final C1950gb m10622y(byte[] bArr, int i10, int i11, C2224va c2224va) throws C2243wb {
        if (!this.f8469b.m10782k()) {
            m10617s();
        }
        try {
            C1838ad.m10034a().m10035b(this.f8469b.getClass()).mo10310d(this.f8469b, bArr, 0, i11, new C2295z9(c2224va));
            return this;
        } catch (C2243wb e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new C2243wb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
