package p607z;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import p062d0.C3494d;
import p062d0.C3501k;
import p518w0.C12393d;

/* JADX INFO: renamed from: z.q3 */
/* JADX INFO: loaded from: classes.dex */
public class C13566q3 {

    /* JADX INFO: renamed from: e */
    public static final Size f49425e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f */
    public static final Size f49426f = new Size(320, 240);

    /* JADX INFO: renamed from: g */
    public static final Size f49427g = new Size(640, 480);

    /* JADX INFO: renamed from: h */
    public static final Object f49428h = new Object();

    /* JADX INFO: renamed from: i */
    public static volatile C13566q3 f49429i;

    /* JADX INFO: renamed from: a */
    public final DisplayManager f49430a;

    /* JADX INFO: renamed from: b */
    public volatile Size f49431b = null;

    /* JADX INFO: renamed from: c */
    public final C3501k f49432c = new C3501k();

    /* JADX INFO: renamed from: d */
    public final C3494d f49433d = new C3494d();

    public C13566q3(Context context) {
        this.f49430a = (DisplayManager) context.getSystemService("display");
    }

    /* JADX INFO: renamed from: c */
    public static C13566q3 m51579c(Context context) {
        if (f49429i == null) {
            synchronized (f49428h) {
                try {
                    if (f49429i == null) {
                        f49429i = new C13566q3(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f49429i;
    }

    /* JADX INFO: renamed from: a */
    public final Size m51580a() {
        Size sizeM51581b = m51581b();
        int width = sizeM51581b.getWidth() * sizeM51581b.getHeight();
        Size size = f49425e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeM51581b = size;
        }
        return this.f49432c.m18578a(sizeM51581b);
    }

    /* JADX INFO: renamed from: b */
    public final Size m51581b() {
        Point point = new Point();
        m51582d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (C12393d.m47852d(size, f49426f) && (size = this.f49433d.m18565a()) == null) {
            size = f49427g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* JADX INFO: renamed from: d */
    public Display m51582d(boolean z10) {
        Display[] displays = this.f49430a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayM51583e = m51583e(displays, z10);
        if (displayM51583e == null && z10) {
            displayM51583e = m51583e(displays, false);
        }
        if (displayM51583e != null) {
            return displayM51583e;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    /* JADX INFO: renamed from: e */
    public final Display m51583e(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    /* JADX INFO: renamed from: f */
    public Size m51584f() {
        if (this.f49431b != null) {
            return this.f49431b;
        }
        this.f49431b = m51580a();
        return this.f49431b;
    }

    /* JADX INFO: renamed from: g */
    public void m51585g() {
        this.f49431b = m51580a();
    }
}
