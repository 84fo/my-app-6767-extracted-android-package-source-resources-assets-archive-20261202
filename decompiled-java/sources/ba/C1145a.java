package ba;

import android.content.Context;
import androidx.annotation.NonNull;
import ca.C1518a;
import p128fb.C5005b;
import p128fb.C5011c;
import p268l9.C7480a;

/* JADX INFO: renamed from: ba.a */
/* JADX INFO: loaded from: classes.dex */
public class C1145a {

    /* JADX INFO: renamed from: a */
    @NonNull
    public static final C7480a.g f4813a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public static final C7480a f4814b;

    /* JADX INFO: renamed from: c */
    public static final C5005b f4815c;

    static {
        C7480a.g gVar = new C7480a.g();
        f4813a = gVar;
        f4814b = new C7480a("Fido.U2F_ZERO_PARTY_API", new C5011c(), gVar);
        f4815c = new C5005b();
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C1518a m6422a(@NonNull Context context) {
        return new C1518a(context);
    }
}
