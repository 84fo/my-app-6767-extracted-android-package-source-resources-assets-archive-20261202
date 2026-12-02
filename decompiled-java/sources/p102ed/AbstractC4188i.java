package p102ed;

import android.animation.Animator;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p377q5.AbstractC10229b;

/* JADX INFO: renamed from: ed.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4188i<T extends Animator> {

    /* JADX INFO: renamed from: a */
    public C4189j f17258a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC4187h.a> f17259b = new ArrayList();

    public AbstractC4188i(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            this.f17259b.add(new AbstractC4187h.a());
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20599a();

    /* JADX INFO: renamed from: b */
    public float m20651b(int i10, int i11, int i12) {
        return (i10 - i11) / i12;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo20600c();

    /* JADX INFO: renamed from: d */
    public abstract void mo20601d(@NonNull AbstractC10229b abstractC10229b);

    /* JADX INFO: renamed from: e */
    public void m20652e(@NonNull C4189j c4189j) {
        this.f17258a = c4189j;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo20602f();

    /* JADX INFO: renamed from: g */
    public abstract void mo20603g();

    /* JADX INFO: renamed from: h */
    public abstract void mo20604h();
}
