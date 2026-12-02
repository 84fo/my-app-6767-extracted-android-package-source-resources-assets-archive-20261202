package p214j9;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;
import p361p9.C9977c;

/* JADX INFO: renamed from: j9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6776a extends AbstractC9975a {

    @NonNull
    public static final Parcelable.Creator<C6776a> CREATOR = new C6782d();

    /* JADX INFO: renamed from: f */
    @NonNull
    public final Intent f26177f;

    public C6776a(@NonNull Intent intent) {
        this.f26177f = intent;
    }

    @NonNull
    /* JADX INFO: renamed from: A3 */
    public Intent m28716A3() {
        return this.f26177f;
    }

    /* JADX INFO: renamed from: B3 */
    public String m28717B3() {
        String stringExtra = this.f26177f.getStringExtra("google.message_id");
        return stringExtra == null ? this.f26177f.getStringExtra("message_id") : stringExtra;
    }

    /* JADX INFO: renamed from: C3 */
    public final Integer m28718C3() {
        if (this.f26177f.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f26177f.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, this.f26177f, i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }
}
