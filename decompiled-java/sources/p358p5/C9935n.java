package p358p5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: p5.n */
/* JADX INFO: loaded from: classes.dex */
public class C9935n {

    /* JADX INFO: renamed from: a */
    public Context f37348a;

    /* JADX INFO: renamed from: b */
    public int f37349b = -1;

    /* JADX INFO: renamed from: c */
    public ViewGroup f37350c;

    /* JADX INFO: renamed from: d */
    public View f37351d;

    /* JADX INFO: renamed from: e */
    public Runnable f37352e;

    /* JADX INFO: renamed from: f */
    public Runnable f37353f;

    public C9935n(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f37350c = viewGroup;
        this.f37351d = view;
    }

    /* JADX INFO: renamed from: c */
    public static C9935n m39675c(@NonNull ViewGroup viewGroup) {
        return (C9935n) viewGroup.getTag(C9931l.f37341c);
    }

    /* JADX INFO: renamed from: f */
    public static void m39676f(@NonNull ViewGroup viewGroup, C9935n c9935n) {
        viewGroup.setTag(C9931l.f37341c, c9935n);
    }

    /* JADX INFO: renamed from: a */
    public void m39677a() {
        if (this.f37349b > 0 || this.f37351d != null) {
            m39679d().removeAllViews();
            if (this.f37349b > 0) {
                LayoutInflater.from(this.f37348a).inflate(this.f37349b, this.f37350c);
            } else {
                this.f37350c.addView(this.f37351d);
            }
        }
        Runnable runnable = this.f37352e;
        if (runnable != null) {
            runnable.run();
        }
        m39676f(this.f37350c, this);
    }

    /* JADX INFO: renamed from: b */
    public void m39678b() {
        Runnable runnable;
        if (m39675c(this.f37350c) != this || (runnable = this.f37353f) == null) {
            return;
        }
        runnable.run();
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public ViewGroup m39679d() {
        return this.f37350c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m39680e() {
        return this.f37349b > 0;
    }
}
