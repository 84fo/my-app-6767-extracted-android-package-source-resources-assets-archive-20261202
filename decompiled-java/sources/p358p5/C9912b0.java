package p358p5;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: p5.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C9912b0 extends AbstractC9941q {

    /* JADX INFO: renamed from: S */
    public int f37265S;

    /* JADX INFO: renamed from: Q */
    public ArrayList<AbstractC9941q> f37263Q = new ArrayList<>();

    /* JADX INFO: renamed from: R */
    public boolean f37264R = true;

    /* JADX INFO: renamed from: T */
    public boolean f37266T = false;

    /* JADX INFO: renamed from: U */
    public int f37267U = 0;

    /* JADX INFO: renamed from: p5.b0$a */
    public class a extends C9948x {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9941q f37268a;

        public a(AbstractC9941q abstractC9941q) {
            this.f37268a = abstractC9941q;
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            this.f37268a.mo39596u0();
            abstractC9941q.mo39592q0(this);
        }
    }

    /* JADX INFO: renamed from: p5.b0$b */
    public class b extends C9948x {
        public b() {
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            C9912b0.this.f37263Q.remove(abstractC9941q);
            if (C9912b0.this.mo39586a0()) {
                return;
            }
            C9912b0.this.m39735m0(AbstractC9941q.i.f37449c, false);
            C9912b0 c9912b0 = C9912b0.this;
            c9912b0.f37391B = true;
            c9912b0.m39735m0(AbstractC9941q.i.f37448b, false);
        }
    }

    /* JADX INFO: renamed from: p5.b0$c */
    public static class c extends C9948x {

        /* JADX INFO: renamed from: a */
        public C9912b0 f37271a;

        public c(C9912b0 c9912b0) {
            this.f37271a = c9912b0;
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            C9912b0 c9912b0 = this.f37271a;
            int i10 = c9912b0.f37265S - 1;
            c9912b0.f37265S = i10;
            if (i10 == 0) {
                c9912b0.f37266T = false;
                c9912b0.m39742y();
            }
            abstractC9941q.mo39592q0(this);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
            C9912b0 c9912b0 = this.f37271a;
            if (c9912b0.f37266T) {
                return;
            }
            c9912b0.m39712D0();
            this.f37271a.f37266T = true;
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: A0 */
    public void mo39568A0(AbstractC9929k abstractC9929k) {
        super.mo39568A0(abstractC9929k);
        this.f37267U |= 4;
        if (this.f37263Q != null) {
            for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
                this.f37263Q.get(i10).mo39568A0(abstractC9929k);
            }
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: B0 */
    public void mo39569B0(AbstractC9950z abstractC9950z) {
        super.mo39569B0(abstractC9950z);
        this.f37267U |= 2;
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39569B0(abstractC9950z);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: E0 */
    public String mo39571E0(String str) {
        String strMo39571E0 = super.mo39571E0(str);
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strMo39571E0);
            sb2.append("\n");
            sb2.append(this.f37263Q.get(i10).mo39571E0(str + "  "));
            strMo39571E0 = sb2.toString();
        }
        return strMo39571E0;
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39587c(@NonNull AbstractC9941q.h hVar) {
        return (C9912b0) super.mo39587c(hVar);
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39588e(@NonNull View view) {
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            this.f37263Q.get(i10).mo39588e(view);
        }
        return (C9912b0) super.mo39588e(view);
    }

    @NonNull
    /* JADX INFO: renamed from: H0 */
    public C9912b0 m39574H0(@NonNull AbstractC9941q abstractC9941q) {
        m39575I0(abstractC9941q);
        long j10 = this.f37404c;
        if (j10 >= 0) {
            abstractC9941q.mo39600x0(j10);
        }
        if ((this.f37267U & 1) != 0) {
            abstractC9941q.mo39603z0(m39713F());
        }
        if ((this.f37267U & 2) != 0) {
            abstractC9941q.mo39569B0(m39717M());
        }
        if ((this.f37267U & 4) != 0) {
            abstractC9941q.mo39568A0(m39716J());
        }
        if ((this.f37267U & 8) != 0) {
            abstractC9941q.mo39601y0(m39711D());
        }
        return this;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m39575I0(@NonNull AbstractC9941q abstractC9941q) {
        this.f37263Q.add(abstractC9941q);
        abstractC9941q.f37419r = this;
    }

    /* JADX INFO: renamed from: J0 */
    public AbstractC9941q m39576J0(int i10) {
        if (i10 < 0 || i10 >= this.f37263Q.size()) {
            return null;
        }
        return this.f37263Q.get(i10);
    }

    /* JADX INFO: renamed from: K0 */
    public int m39577K0() {
        return this.f37263Q.size();
    }

    /* JADX INFO: renamed from: L0 */
    public final int m39578L0(long j10) {
        for (int i10 = 1; i10 < this.f37263Q.size(); i10++) {
            if (this.f37263Q.get(i10).f37401L > j10) {
                return i10 - 1;
            }
        }
        return this.f37263Q.size() - 1;
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39592q0(@NonNull AbstractC9941q.h hVar) {
        return (C9912b0) super.mo39592q0(hVar);
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39593r0(@NonNull View view) {
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            this.f37263Q.get(i10).mo39593r0(view);
        }
        return (C9912b0) super.mo39593r0(view);
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39600x0(long j10) {
        ArrayList<AbstractC9941q> arrayList;
        super.mo39600x0(j10);
        if (this.f37404c >= 0 && (arrayList = this.f37263Q) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f37263Q.get(i10).mo39600x0(j10);
            }
        }
        return this;
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39603z0(TimeInterpolator timeInterpolator) {
        this.f37267U |= 1;
        ArrayList<AbstractC9941q> arrayList = this.f37263Q;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f37263Q.get(i10).mo39603z0(timeInterpolator);
            }
        }
        return (C9912b0) super.mo39603z0(timeInterpolator);
    }

    @NonNull
    /* JADX INFO: renamed from: Q0 */
    public C9912b0 m39583Q0(int i10) {
        if (i10 == 0) {
            this.f37264R = true;
            return this;
        }
        if (i10 == 1) {
            this.f37264R = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public C9912b0 mo39570C0(long j10) {
        return (C9912b0) super.mo39570C0(j10);
    }

    /* JADX INFO: renamed from: S0 */
    public final void m39585S0() {
        c cVar = new c(this);
        ArrayList<AbstractC9941q> arrayList = this.f37263Q;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC9941q abstractC9941q = arrayList.get(i10);
            i10++;
            abstractC9941q.mo39587c(cVar);
        }
        this.f37265S = this.f37263Q.size();
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: a0 */
    public boolean mo39586a0() {
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            if (this.f37263Q.get(i10).mo39586a0()) {
                return true;
            }
        }
        return false;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!this.f37263Q.get(i10).mo39546c0()) {
                return false;
            }
        }
        return true;
    }

    @Override // p358p5.AbstractC9941q
    public void cancel() {
        super.cancel();
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).cancel();
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: l */
    public void mo39547l(@NonNull C9916d0 c9916d0) {
        if (m39726e0(c9916d0.f37290b)) {
            ArrayList<AbstractC9941q> arrayList = this.f37263Q;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                AbstractC9941q abstractC9941q = arrayList.get(i10);
                i10++;
                AbstractC9941q abstractC9941q2 = abstractC9941q;
                if (abstractC9941q2.m39726e0(c9916d0.f37290b)) {
                    abstractC9941q2.mo39547l(c9916d0);
                    c9916d0.f37291c.add(abstractC9941q2);
                }
            }
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: n0 */
    public void mo39589n0(View view) {
        super.mo39589n0(view);
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39589n0(view);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: p */
    public void mo39590p(C9916d0 c9916d0) {
        super.mo39590p(c9916d0);
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39590p(c9916d0);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: p0 */
    public void mo39591p0() {
        this.f37399J = 0L;
        b bVar = new b();
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            AbstractC9941q abstractC9941q = this.f37263Q.get(i10);
            abstractC9941q.mo39587c(bVar);
            abstractC9941q.mo39591p0();
            long jM39724X = abstractC9941q.m39724X();
            if (this.f37264R) {
                this.f37399J = Math.max(this.f37399J, jM39724X);
            } else {
                long j10 = this.f37399J;
                abstractC9941q.f37401L = j10;
                this.f37399J = j10 + jM39724X;
            }
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: q */
    public void mo39548q(@NonNull C9916d0 c9916d0) {
        if (m39726e0(c9916d0.f37290b)) {
            ArrayList<AbstractC9941q> arrayList = this.f37263Q;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                AbstractC9941q abstractC9941q = arrayList.get(i10);
                i10++;
                AbstractC9941q abstractC9941q2 = abstractC9941q;
                if (abstractC9941q2.m39726e0(c9916d0.f37290b)) {
                    abstractC9941q2.mo39548q(c9916d0);
                    c9916d0.f37291c.add(abstractC9941q2);
                }
            }
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: s0 */
    public void mo39594s0(View view) {
        super.mo39594s0(view);
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39594s0(view);
        }
    }

    @Override // p358p5.AbstractC9941q
    @NonNull
    /* JADX INFO: renamed from: t */
    public AbstractC9941q clone() {
        C9912b0 c9912b0 = (C9912b0) super.clone();
        c9912b0.f37263Q = new ArrayList<>();
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            c9912b0.m39575I0(this.f37263Q.get(i10).clone());
        }
        return c9912b0;
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: u0 */
    public void mo39596u0() {
        if (this.f37263Q.isEmpty()) {
            m39712D0();
            m39742y();
            return;
        }
        m39585S0();
        int i10 = 0;
        if (this.f37264R) {
            ArrayList<AbstractC9941q> arrayList = this.f37263Q;
            int size = arrayList.size();
            while (i10 < size) {
                AbstractC9941q abstractC9941q = arrayList.get(i10);
                i10++;
                abstractC9941q.mo39596u0();
            }
            return;
        }
        for (int i11 = 1; i11 < this.f37263Q.size(); i11++) {
            this.f37263Q.get(i11 - 1).mo39587c(new a(this.f37263Q.get(i11)));
        }
        AbstractC9941q abstractC9941q2 = this.f37263Q.get(0);
        if (abstractC9941q2 != null) {
            abstractC9941q2.mo39596u0();
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: v */
    public void mo39597v(@NonNull ViewGroup viewGroup, @NonNull C9918e0 c9918e0, @NonNull C9918e0 c9918e1, @NonNull ArrayList<C9916d0> arrayList, @NonNull ArrayList<C9916d0> arrayList2) {
        long jM39719R = m39719R();
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9941q abstractC9941q = this.f37263Q.get(i10);
            if (jM39719R > 0 && (this.f37264R || i10 == 0)) {
                long jM39719R2 = abstractC9941q.m39719R();
                if (jM39719R2 > 0) {
                    abstractC9941q.mo39570C0(jM39719R2 + jM39719R);
                } else {
                    abstractC9941q.mo39570C0(jM39719R);
                }
            }
            abstractC9941q.mo39597v(viewGroup, c9918e0, c9918e1, arrayList, arrayList2);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: v0 */
    public void mo39598v0(boolean z10) {
        super.mo39598v0(z10);
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39598v0(z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: w0 */
    public void mo39599w0(long j10, long j11) {
        long j12;
        long jM39724X = m39724X();
        long j13 = 0;
        if (this.f37419r != null) {
            if (j10 < 0 && j11 < 0) {
                return;
            }
            if (j10 > jM39724X && j11 > jM39724X) {
                return;
            }
        }
        boolean z10 = j10 < j11;
        if ((j10 >= 0 && j11 < 0) || (j10 <= jM39724X && j11 > jM39724X)) {
            this.f37391B = false;
            m39735m0(AbstractC9941q.i.f37447a, z10);
        }
        if (!this.f37264R) {
            int iM39578L0 = m39578L0(j11);
            if (j10 >= j11) {
                while (true) {
                    if (iM39578L0 < this.f37263Q.size()) {
                        AbstractC9941q abstractC9941q = this.f37263Q.get(iM39578L0);
                        long j14 = abstractC9941q.f37401L;
                        j12 = j13;
                        long j15 = j10 - j14;
                        if (j15 < j12) {
                            break;
                        }
                        abstractC9941q.mo39599w0(j15, j11 - j14);
                        iM39578L0++;
                        j13 = j12;
                    }
                }
            } else {
                j12 = 0;
                while (iM39578L0 >= 0) {
                    AbstractC9941q abstractC9941q2 = this.f37263Q.get(iM39578L0);
                    long j16 = abstractC9941q2.f37401L;
                    long j17 = j10 - j16;
                    abstractC9941q2.mo39599w0(j17, j11 - j16);
                    if (j17 >= 0) {
                        break;
                    } else {
                        iM39578L0--;
                    }
                }
            }
            if (this.f37419r != null) {
                if ((j10 > jM39724X || j11 > jM39724X) && (j10 >= 0 || j11 < j12)) {
                    return;
                }
                if (j10 > jM39724X) {
                    this.f37391B = true;
                }
                m39735m0(AbstractC9941q.i.f37448b, z10);
            }
        }
        for (int i10 = 0; i10 < this.f37263Q.size(); i10++) {
            this.f37263Q.get(i10).mo39599w0(j10, j11);
        }
        j12 = j13;
        if (this.f37419r != null) {
            if (j10 > jM39724X) {
                return;
            } else {
                return;
            }
            if (j10 > jM39724X) {
                this.f37391B = true;
            }
            m39735m0(AbstractC9941q.i.f37448b, z10);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: y0 */
    public void mo39601y0(AbstractC9941q.e eVar) {
        super.mo39601y0(eVar);
        this.f37267U |= 8;
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39601y0(eVar);
        }
    }

    @Override // p358p5.AbstractC9941q
    /* JADX INFO: renamed from: z */
    public void mo39602z(ViewGroup viewGroup) {
        super.mo39602z(viewGroup);
        int size = this.f37263Q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37263Q.get(i10).mo39602z(viewGroup);
        }
    }
}
