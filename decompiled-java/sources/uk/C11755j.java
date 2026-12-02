package uk;

import android.graphics.Point;
import android.view.MotionEvent;

/* JADX INFO: renamed from: uk.j */
/* JADX INFO: loaded from: classes2.dex */
public class C11755j {

    /* JADX INFO: renamed from: i */
    public a f43071i;

    /* JADX INFO: renamed from: a */
    public Point f43063a = new Point();

    /* JADX INFO: renamed from: b */
    public Point f43064b = new Point();

    /* JADX INFO: renamed from: c */
    public Point f43065c = new Point();

    /* JADX INFO: renamed from: d */
    public Point f43066d = new Point();

    /* JADX INFO: renamed from: g */
    public int f43069g = -1;

    /* JADX INFO: renamed from: h */
    public float f43070h = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f43067e = -1;

    /* JADX INFO: renamed from: f */
    public int f43068f = -1;

    /* JADX INFO: renamed from: uk.j$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo45521b(C11755j c11755j);
    }

    public C11755j(a aVar) {
        this.f43071i = aVar;
    }

    /* JADX INFO: renamed from: a */
    public Point m45554a() {
        return this.f43067e != -1 ? this.f43065c : new Point();
    }

    /* JADX INFO: renamed from: b */
    public Point m45555b() {
        return this.f43068f != -1 ? this.f43066d : new Point();
    }

    /* JADX INFO: renamed from: c */
    public float m45556c() {
        return this.f43070h;
    }

    /* JADX INFO: renamed from: d */
    public int m45557d() {
        return this.f43069g;
    }

    /* JADX INFO: renamed from: e */
    public boolean m45558e(MotionEvent motionEvent) {
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f43069g = 2;
                    if (this.f43067e != -1 && this.f43068f != -1) {
                        this.f43071i.mo45521b(this);
                    }
                    this.f43070h = 1.0f;
                    this.f43067e = -1;
                } else if (actionMasked == 2) {
                    int i10 = this.f43067e;
                    if (i10 != -1 && this.f43068f != -1) {
                        this.f43069g = 1;
                        this.f43065c.x = (int) motionEvent.getX(motionEvent.findPointerIndex(i10));
                        this.f43065c.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43067e));
                        this.f43066d.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43068f));
                        this.f43066d.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43068f));
                        m45559f();
                        a aVar = this.f43071i;
                        if (aVar != null) {
                            aVar.mo45521b(this);
                        }
                    }
                } else if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        this.f43069g = 2;
                        if (this.f43067e != -1 && this.f43068f != -1) {
                            this.f43071i.mo45521b(this);
                        }
                        this.f43070h = 1.0f;
                        this.f43068f = -1;
                    }
                } else if (this.f43068f == -1) {
                    this.f43068f = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f43063a.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43067e));
                    this.f43063a.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43067e));
                    this.f43064b.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43068f));
                    this.f43064b.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43068f));
                    this.f43065c.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43067e));
                    this.f43065c.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43067e));
                    this.f43066d.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43068f));
                    this.f43066d.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43068f));
                    this.f43069g = 0;
                    if (this.f43067e != -1) {
                        this.f43071i.mo45521b(this);
                    }
                }
            } else if (this.f43067e == -1) {
                this.f43067e = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.f43068f = -1;
                this.f43069g = 0;
            }
        } catch (IllegalArgumentException unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m45559f() {
        Point point = this.f43064b;
        int i10 = point.x;
        Point point2 = this.f43063a;
        double dSqrt = Math.sqrt(Math.pow(i10 - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
        Point point3 = this.f43066d;
        int i11 = point3.x;
        Point point4 = this.f43065c;
        double dSqrt2 = Math.sqrt(Math.pow(i11 - point4.x, 2.0d) + Math.pow(point3.y - point4.y, 2.0d));
        if (dSqrt != 0.0d) {
            this.f43070h = (float) (dSqrt2 / dSqrt);
        } else {
            this.f43070h = 1.0f;
        }
    }
}
