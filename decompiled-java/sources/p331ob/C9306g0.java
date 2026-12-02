package p331ob;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: ob.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9306g0 extends AbstractC9975a implements Iterable<String> {
    public static final Parcelable.Creator<C9306g0> CREATOR = new C9323h0();

    /* JADX INFO: renamed from: f */
    public final Bundle f35352f;

    public C9306g0(Bundle bundle) {
        this.f35352f = bundle;
    }

    /* JADX INFO: renamed from: A3 */
    public final Long m37813A3(String str) {
        return Long.valueOf(this.f35352f.getLong(str));
    }

    /* JADX INFO: renamed from: B3 */
    public final Double m37814B3(String str) {
        return Double.valueOf(this.f35352f.getDouble("value"));
    }

    /* JADX INFO: renamed from: C3 */
    public final String m37815C3(String str) {
        return this.f35352f.getString(str);
    }

    /* JADX INFO: renamed from: D3 */
    public final Bundle m37816D3() {
        return new Bundle(this.f35352f);
    }

    /* JADX INFO: renamed from: E3 */
    public final /* synthetic */ Bundle m37817E3() {
        return this.f35352f;
    }

    /* JADX INFO: renamed from: a */
    public final Object m37818a(String str) {
        return this.f35352f.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C9289f0(this);
    }

    public final String toString() {
        return this.f35352f.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 2, m37816D3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    public final int zze() {
        return this.f35352f.size();
    }
}
