package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import p144g0.C5572v2;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: androidx.camera.view.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0310c {

    /* JADX INFO: renamed from: a */
    public Size f1585a;

    /* JADX INFO: renamed from: b */
    public FrameLayout f1586b;

    /* JADX INFO: renamed from: c */
    public final C0309b f1587c;

    /* JADX INFO: renamed from: d */
    public boolean f1588d = false;

    /* JADX INFO: renamed from: androidx.camera.view.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo1649a();
    }

    public AbstractC0310c(FrameLayout frameLayout, C0309b c0309b) {
        this.f1586b = frameLayout;
        this.f1587c = c0309b;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m1640a() {
        Bitmap bitmapMo1642c = mo1642c();
        if (bitmapMo1642c == null) {
            return null;
        }
        return this.f1587c.m1623a(bitmapMo1642c, new Size(this.f1586b.getWidth(), this.f1586b.getHeight()), this.f1586b.getLayoutDirection());
    }

    /* JADX INFO: renamed from: b */
    public abstract View mo1641b();

    /* JADX INFO: renamed from: c */
    public abstract Bitmap mo1642c();

    /* JADX INFO: renamed from: d */
    public abstract void mo1643d();

    /* JADX INFO: renamed from: e */
    public abstract void mo1644e();

    /* JADX INFO: renamed from: f */
    public void m1645f() {
        this.f1588d = true;
        m1647h();
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo1646g(C5572v2 c5572v2, a aVar);

    /* JADX INFO: renamed from: h */
    public void m1647h() {
        View viewMo1641b = mo1641b();
        if (viewMo1641b == null || !this.f1588d) {
            return;
        }
        this.f1587c.m1639s(new Size(this.f1586b.getWidth(), this.f1586b.getHeight()), this.f1586b.getLayoutDirection(), viewMo1641b);
    }

    /* JADX INFO: renamed from: i */
    public abstract InterfaceFutureC10017x<Void> mo1648i();
}
