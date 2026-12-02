package uk;

import android.graphics.Point;
import android.view.MotionEvent;

/* JADX INFO: renamed from: uk.i */
/* JADX INFO: loaded from: classes2.dex */
public class C11754i {

    /* JADX INFO: renamed from: h */
    public a f43062h;

    /* JADX INFO: renamed from: a */
    public Point f43055a = new Point();

    /* JADX INFO: renamed from: b */
    public Point f43056b = new Point();

    /* JADX INFO: renamed from: c */
    public Point f43057c = new Point();

    /* JADX INFO: renamed from: f */
    public float f43060f = 0.0f;

    /* JADX INFO: renamed from: g */
    public int f43061g = -1;

    /* JADX INFO: renamed from: d */
    public int f43058d = -1;

    /* JADX INFO: renamed from: e */
    public int f43059e = -1;

    /* JADX INFO: renamed from: uk.i$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo45520a(C11754i c11754i);
    }

    public C11754i(a aVar) {
        this.f43062h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m45548a(float f10, float f11, float f12, float f13) {
        int i10 = (int) (f10 - f12);
        int i11 = (int) (f11 - f13);
        Point point = this.f43057c;
        Point point2 = this.f43056b;
        int i12 = point2.x;
        Point point3 = this.f43055a;
        int i13 = i12 - point3.x;
        point.x = i13;
        int i14 = point2.y - point3.y;
        point.y = i14;
        double dAtan2 = Math.atan2((i10 * i14) - (i11 * i13), (i13 * i10) + (i14 * i11));
        Point point4 = this.f43056b;
        point4.x = (int) f10;
        point4.y = (int) f11;
        Point point5 = this.f43055a;
        point5.x = (int) f12;
        point5.y = (int) f13;
        this.f43060f -= (float) dAtan2;
    }

    /* JADX INFO: renamed from: b */
    public float m45549b() {
        return this.f43060f;
    }

    /* JADX INFO: renamed from: c */
    public Point m45550c() {
        return this.f43058d != -1 ? this.f43055a : new Point();
    }

    /* JADX INFO: renamed from: d */
    public Point m45551d() {
        return this.f43059e != -1 ? this.f43056b : new Point();
    }

    /* JADX INFO: renamed from: e */
    public int m45552e() {
        return this.f43061g;
    }

    /* JADX INFO: renamed from: f */
    public boolean m45553f(MotionEvent motionEvent) {
        float x5;
        float y10;
        float y11;
        float x10;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f43061g = 2;
                if (this.f43058d != -1 && this.f43059e != -1) {
                    this.f43062h.mo45520a(this);
                }
                this.f43060f = 0.0f;
                this.f43058d = -1;
            } else if (actionMasked == 2) {
                int i10 = this.f43058d;
                if (i10 != -1 && this.f43059e != -1) {
                    this.f43061g = 1;
                    int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f43059e);
                    if (iFindPointerIndex == -1 || iFindPointerIndex >= motionEvent.getPointerCount()) {
                        x5 = -1.0f;
                        y10 = -1.0f;
                    } else {
                        x5 = motionEvent.getX(motionEvent.findPointerIndex(this.f43058d));
                        y10 = motionEvent.getY(motionEvent.findPointerIndex(this.f43058d));
                    }
                    if (iFindPointerIndex2 == -1 || iFindPointerIndex2 >= motionEvent.getPointerCount()) {
                        y11 = -1.0f;
                        x10 = -1.0f;
                    } else {
                        x10 = motionEvent.getX(motionEvent.findPointerIndex(this.f43059e));
                        y11 = motionEvent.getY(motionEvent.findPointerIndex(this.f43059e));
                    }
                    if (x10 != -1.0f && y11 != -1.0f && x5 != -1.0f && y10 != -1.0f) {
                        m45548a(x10, y11, x5, y10);
                    }
                    a aVar = this.f43062h;
                    if (aVar != null) {
                        aVar.mo45520a(this);
                    }
                }
            } else if (actionMasked != 5) {
                if (actionMasked == 6) {
                    this.f43061g = 2;
                    if (this.f43058d != -1 && this.f43059e != -1) {
                        this.f43062h.mo45520a(this);
                    }
                    this.f43060f = 0.0f;
                    this.f43059e = -1;
                }
            } else if (this.f43059e == -1) {
                this.f43059e = motionEvent.getPointerId(motionEvent.getActionIndex());
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f43058d);
                int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f43059e);
                if (iFindPointerIndex3 != -1 && iFindPointerIndex3 < motionEvent.getPointerCount()) {
                    this.f43055a.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43058d));
                    this.f43055a.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43058d));
                }
                if (iFindPointerIndex4 != -1 && iFindPointerIndex4 < motionEvent.getPointerCount()) {
                    this.f43056b.x = (int) motionEvent.getX(motionEvent.findPointerIndex(this.f43059e));
                    this.f43056b.y = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f43059e));
                }
                Point point = this.f43057c;
                Point point2 = this.f43056b;
                int i11 = point2.x;
                Point point3 = this.f43055a;
                point.x = i11 - point3.x;
                point.y = point2.y - point3.y;
                if (this.f43058d != -1) {
                    this.f43062h.mo45520a(this);
                }
            }
        } else if (this.f43058d == -1) {
            this.f43058d = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.f43059e = -1;
            this.f43061g = 0;
            this.f43060f = 0.0f;
        }
        return true;
    }
}
