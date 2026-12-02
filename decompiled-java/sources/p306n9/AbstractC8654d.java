package p306n9;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataHolder;
import p329o9.C9177s;

/* JADX INFO: renamed from: n9.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8654d {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final DataHolder f33092a;

    /* JADX INFO: renamed from: b */
    public int f33093b;

    /* JADX INFO: renamed from: c */
    public int f33094c;

    public AbstractC8654d(@NonNull DataHolder dataHolder, int i10) {
        this.f33092a = (DataHolder) C9177s.m37507l(dataHolder);
        m35594o(i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m35586a(@NonNull String str) {
        return this.f33092a.m9781a(str, this.f33093b, this.f33094c);
    }

    /* JADX INFO: renamed from: f */
    public float m35587f(@NonNull String str) {
        return this.f33092a.m9778I3(str, this.f33093b, this.f33094c);
    }

    /* JADX INFO: renamed from: g */
    public int m35588g(@NonNull String str) {
        return this.f33092a.m9770A3(str, this.f33093b, this.f33094c);
    }

    /* JADX INFO: renamed from: i */
    public long m35589i(@NonNull String str) {
        return this.f33092a.m9771B3(str, this.f33093b, this.f33094c);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public String m35590j(@NonNull String str) {
        return this.f33092a.m9774E3(str, this.f33093b, this.f33094c);
    }

    /* JADX INFO: renamed from: k */
    public boolean m35591k(@NonNull String str) {
        return this.f33092a.m9776G3(str);
    }

    /* JADX INFO: renamed from: l */
    public boolean m35592l(@NonNull String str) {
        return this.f33092a.m9777H3(str, this.f33093b, this.f33094c);
    }

    /* JADX INFO: renamed from: n */
    public Uri m35593n(@NonNull String str) {
        String strM9774E3 = this.f33092a.m9774E3(str, this.f33093b, this.f33094c);
        if (strM9774E3 == null) {
            return null;
        }
        return Uri.parse(strM9774E3);
    }

    /* JADX INFO: renamed from: o */
    public final void m35594o(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f33092a.getCount()) {
            z10 = true;
        }
        C9177s.m37511p(z10);
        this.f33093b = i10;
        this.f33094c = this.f33092a.m9775F3(i10);
    }
}
