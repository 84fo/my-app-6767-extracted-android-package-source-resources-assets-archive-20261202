package p301n4;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0716s;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p324o4.C9088b;

/* JADX INFO: renamed from: n4.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8602a {

    /* JADX INFO: renamed from: n4.a$a */
    public interface a<D> {
        /* JADX INFO: renamed from: a */
        void mo20498a(@NonNull C9088b<D> c9088b, D d10);

        @NonNull
        /* JADX INFO: renamed from: b */
        C9088b<D> mo20499b(int i10, Bundle bundle);

        /* JADX INFO: renamed from: c */
        void mo20500c(@NonNull C9088b<D> c9088b);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC0716s & InterfaceC0683c1> AbstractC8602a m35419b(@NonNull T t8) {
        return new C8603b(t8, t8.mo3632w());
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public abstract void mo35420a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract <D> C9088b<D> mo35421c(int i10, Bundle bundle, @NonNull a<D> aVar);

    /* JADX INFO: renamed from: d */
    public abstract void mo35422d();
}
