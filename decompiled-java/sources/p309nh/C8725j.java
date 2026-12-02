package p309nh;

import android.view.MotionEvent;
import p340ok.C9721q;

/* JADX INFO: renamed from: nh.j */
/* JADX INFO: loaded from: classes2.dex */
public class C8725j {

    /* JADX INFO: renamed from: b */
    public static int f33252b = 0;

    /* JADX INFO: renamed from: c */
    public static int f33253c = 1;

    /* JADX INFO: renamed from: d */
    public static int f33254d = 2;

    /* JADX INFO: renamed from: a */
    public int f33255a = f33252b;

    /* JADX INFO: renamed from: a */
    public void m35754a(int i10) {
        this.f33255a = i10;
    }

    /* JADX INFO: renamed from: b */
    public boolean m35755b(MotionEvent motionEvent) {
        int i10 = this.f33255a;
        if (i10 > f33252b) {
            if (i10 == f33253c && (motionEvent.getFlags() & 1) == 1) {
                C9721q.m38942b("rbx.input", "WINDOW_IS_OBSCURED");
                return false;
            }
            if (this.f33255a == f33254d && (motionEvent.getFlags() & 2) == 2) {
                C9721q.m38942b("rbx.input", "WINDOW_IS_PARTIALLY_OBSCURED");
                return false;
            }
        }
        return true;
    }
}
