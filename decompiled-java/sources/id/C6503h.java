package id;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import bd.C1203r;

/* JADX INFO: renamed from: id.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6503h {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static C6499d m27730a(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? m27731b() : new C6500e();
        }
        return new C6505j();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C6499d m27731b() {
        return new C6505j();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static C6501f m27732c() {
        return new C6501f();
    }

    /* JADX INFO: renamed from: d */
    public static void m27733d(@NonNull View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof C6502g) {
            ((C6502g) background).m27693Z(f10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m27734e(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof C6502g) {
            m27735f(view, (C6502g) background);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m27735f(@NonNull View view, @NonNull C6502g c6502g) {
        if (c6502g.m27687S()) {
            c6502g.m27697d0(C1203r.m6600g(view));
        }
    }
}
