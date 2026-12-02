package p291m9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p329o9.C9177s;

/* JADX INFO: renamed from: m9.i */
/* JADX INFO: loaded from: classes.dex */
public class C7930i {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final InterfaceC7933j f29940a;

    public C7930i(@NonNull InterfaceC7933j interfaceC7933j) {
        this.f29940a = interfaceC7933j;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC7933j m32487c(@NonNull Activity activity) {
        return m32488d(new C7927h(activity));
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static InterfaceC7933j m32488d(@NonNull C7927h c7927h) {
        if (c7927h.m32483a()) {
            return C7908a2.m32423b2(c7927h.m32486d());
        }
        if (c7927h.m32484b()) {
            return FragmentC7977x1.m32607a(c7927h.m32485c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    /* JADX INFO: renamed from: a */
    public void m32489a(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public Activity m32490b() {
        Activity activityMo32426g = this.f29940a.mo32426g();
        C9177s.m37507l(activityMo32426g);
        return activityMo32426g;
    }

    /* JADX INFO: renamed from: e */
    public void mo32491e(int i10, int i11, Intent intent) {
    }

    /* JADX INFO: renamed from: f */
    public void mo32492f(Bundle bundle) {
    }

    /* JADX INFO: renamed from: g */
    public void m32493g() {
    }

    /* JADX INFO: renamed from: h */
    public void mo32416h() {
    }

    /* JADX INFO: renamed from: i */
    public void mo32494i(@NonNull Bundle bundle) {
    }

    /* JADX INFO: renamed from: j */
    public void mo32417j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo32418k() {
    }
}
