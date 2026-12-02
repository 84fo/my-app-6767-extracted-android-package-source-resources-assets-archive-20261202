package p040c4;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.NonNull;
import p005a4.C0073h;

/* JADX INFO: renamed from: c4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1458b extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f6191a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile Editable.Factory f6192b;

    /* JADX INFO: renamed from: c */
    public static Class<?> f6193c;

    @SuppressLint({"PrivateApi"})
    public C1458b() {
        try {
            f6193c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C1458b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f6192b == null) {
            synchronized (f6191a) {
                try {
                    if (f6192b == null) {
                        f6192b = new C1458b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f6192b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence charSequence) {
        Class<?> cls = f6193c;
        return cls != null ? C0073h.m168c(cls, charSequence) : super.newEditable(charSequence);
    }
}
