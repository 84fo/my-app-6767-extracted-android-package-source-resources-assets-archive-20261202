package p100ea;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Parcel;
import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.games.PlayerEntity;
import p243ka.C7081d;
import p243ka.C7082e;
import p243ka.InterfaceC7079b;

/* JADX INFO: renamed from: ea.n */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ParcelCreator"})
public final class C4145n extends C4153v implements InterfaceC4142k {

    /* JADX INFO: renamed from: d */
    public final C7082e f17144d;

    /* JADX INFO: renamed from: e */
    public final C4144m f17145e;

    /* JADX INFO: renamed from: f */
    public final C7081d f17146f;

    /* JADX INFO: renamed from: g */
    public final C4136f0 f17147g;

    /* JADX INFO: renamed from: h */
    public final C4149r f17148h;

    public C4145n(@NonNull DataHolder dataHolder, int i10, @NonNull String str) {
        super(dataHolder, i10);
        C7082e c7082e = new C7082e(null);
        this.f17144d = c7082e;
        this.f17146f = new C7081d(dataHolder, i10, c7082e);
        this.f17147g = new C4136f0(dataHolder, i10, c7082e);
        this.f17148h = new C4149r(dataHolder, i10, c7082e);
        if (m35592l(c7082e.f27807k) || m35589i(c7082e.f27807k) == -1) {
            this.f17145e = null;
            return;
        }
        int iM35588g = m35588g(c7082e.f27808l);
        int iM35588g2 = m35588g(c7082e.f27811o);
        C4143l c4143l = new C4143l(iM35588g, m35589i(c7082e.f27809m), m35589i(c7082e.f27810n));
        this.f17145e = new C4144m(m35589i(c7082e.f27807k), m35589i(c7082e.f27813q), c4143l, iM35588g != iM35588g2 ? new C4143l(iM35588g2, m35589i(c7082e.f27810n), m35589i(c7082e.f27812p)) : c4143l);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: E */
    public final Uri mo9828E() {
        return m35593n(this.f17144d.f27802f);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: I1 */
    public final Uri mo9829I1() {
        return m35593n(this.f17144d.f27786C);
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: c */
    public final boolean mo9830c() {
        String str = this.f17144d.f27796M;
        return m35591k(str) && m35586a(str);
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: c1 */
    public final InterfaceC4146o mo9831c1() {
        C4136f0 c4136f0 = this.f17147g;
        if (c4136f0.mo20510c0() == -1 && c4136f0.zza() == null && c4136f0.zzb() == null) {
            return null;
        }
        return c4136f0;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: d */
    public final long mo9832d() {
        String str = this.f17144d.f27790G;
        if (!m35591k(str) || m35592l(str)) {
            return -1L;
        }
        return m35589i(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: e0 */
    public final long mo9833e0() {
        return m35589i(this.f17144d.f27804h);
    }

    public final boolean equals(Object obj) {
        return PlayerEntity.m9823E3(this, obj);
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: g2 */
    public final InterfaceC4131d mo9834g2() {
        C4149r c4149r = this.f17148h;
        if (c4149r.zza()) {
            return c4149r;
        }
        return null;
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public String getBannerImageLandscapeUrl() {
        return m35590j(this.f17144d.f27787D);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public String getBannerImagePortraitUrl() {
        return m35590j(this.f17144d.f27789F);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public String getHiResImageUrl() {
        return m35590j(this.f17144d.f27803g);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public String getIconImageUrl() {
        return m35590j(this.f17144d.f27801e);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public final String getTitle() {
        return m35590j(this.f17144d.f27814r);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: h */
    public final Uri mo9835h() {
        return m35593n(this.f17144d.f27800d);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: h0 */
    public final Uri mo9836h0() {
        return m35593n(this.f17144d.f27788E);
    }

    public final int hashCode() {
        return PlayerEntity.m9822D3(this);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: m */
    public final String mo9837m() {
        return m35590j(this.f17144d.f27799c);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: r3 */
    public final String mo9838r3() {
        return m35590j(this.f17144d.f27797a);
    }

    @Override // p100ea.InterfaceC4142k
    /* JADX INFO: renamed from: s0 */
    public final long mo9839s0() {
        String str = this.f17144d.f27806j;
        if (!m35591k(str) || m35592l(str)) {
            return -1L;
        }
        return m35589i(str);
    }

    @NonNull
    public final String toString() {
        return PlayerEntity.m9824F3(this);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        new PlayerEntity(this).writeToParcel(parcel, i10);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    /* JADX INFO: renamed from: z0 */
    public final C4144m mo9840z0() {
        return this.f17145e;
    }

    @Override // p100ea.InterfaceC4142k
    public final String zza() {
        return m20533p(this.f17144d.f27798b, null);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public final String zzb() {
        return m35590j(this.f17144d.f27784A);
    }

    @Override // p100ea.InterfaceC4142k
    @NonNull
    public final String zzc() {
        return m35590j(this.f17144d.f27785B);
    }

    @Override // p100ea.InterfaceC4142k
    public final boolean zzd() {
        return m35586a(this.f17144d.f27822z);
    }

    @Override // p100ea.InterfaceC4142k
    public final int zze() {
        return m35588g(this.f17144d.f27805i);
    }

    @Override // p100ea.InterfaceC4142k
    public final boolean zzf() {
        return m35586a(this.f17144d.f27815s);
    }

    @Override // p100ea.InterfaceC4142k
    public final InterfaceC7079b zzh() {
        if (m35592l(this.f17144d.f27816t)) {
            return null;
        }
        return this.f17146f;
    }
}
