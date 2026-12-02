package p555x9;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: x9.c */
/* JADX INFO: loaded from: classes.dex */
public class C12811c {

    /* JADX INFO: renamed from: b */
    public static final C12811c f47044b = new C12811c();

    /* JADX INFO: renamed from: a */
    public C12810b f47045a = null;

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C12810b m49091a(@NonNull Context context) {
        return f47044b.m49092b(context);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final synchronized C12810b m49092b(@NonNull Context context) {
        try {
            if (this.f47045a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f47045a = new C12810b(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f47045a;
    }
}
