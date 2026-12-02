package com.google.android.gms.internal.measurement;

import android.content.Context;
import je.InterfaceC6871s;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p8 */
/* JADX INFO: loaded from: classes.dex */
public final class C2114p8 extends AbstractC2023k9 {

    /* JADX INFO: renamed from: a */
    public final Context f8804a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6871s f8805b;

    public C2114p8(Context context, InterfaceC6871s interfaceC6871s) {
        this.f8804a = context;
        this.f8805b = interfaceC6871s;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2023k9
    /* JADX INFO: renamed from: a */
    public final Context mo10760a() {
        return this.f8804a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2023k9
    /* JADX INFO: renamed from: b */
    public final InterfaceC6871s mo10761b() {
        return this.f8805b;
    }

    public final boolean equals(Object obj) {
        InterfaceC6871s interfaceC6871s;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2023k9) {
            AbstractC2023k9 abstractC2023k9 = (AbstractC2023k9) obj;
            if (this.f8804a.equals(abstractC2023k9.mo10760a()) && ((interfaceC6871s = this.f8805b) != null ? interfaceC6871s.equals(abstractC2023k9.mo10761b()) : abstractC2023k9.mo10761b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f8804a.hashCode() ^ 1000003;
        InterfaceC6871s interfaceC6871s = this.f8805b;
        return (iHashCode * 1000003) ^ (interfaceC6871s == null ? 0 : interfaceC6871s.hashCode());
    }

    public final String toString() {
        String string = this.f8804a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f8805b);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb2.append("FlagsContext{context=");
        sb2.append(string);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
