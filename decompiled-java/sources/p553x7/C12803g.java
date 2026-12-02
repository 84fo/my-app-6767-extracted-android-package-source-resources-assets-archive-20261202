package p553x7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: x7.g */
/* JADX INFO: loaded from: classes.dex */
public class C12803g {

    /* JADX INFO: renamed from: g */
    public static boolean f46607g = true;

    /* JADX INFO: renamed from: a */
    public f0 f46608a = null;

    /* JADX INFO: renamed from: b */
    public String f46609b = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: c */
    public String f46610c = BuildConfig.FLAVOR;

    /* JADX INFO: renamed from: d */
    public float f46611d = 96.0f;

    /* JADX INFO: renamed from: e */
    public C12798b.r f46612e = new C12798b.r();

    /* JADX INFO: renamed from: f */
    public Map<String, l0> f46613f = new HashMap();

    /* JADX INFO: renamed from: x7.g$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46614a;

        static {
            int[] iArr = new int[d1.values().length];
            f46614a = iArr;
            try {
                iArr[d1.px.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46614a[d1.em.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46614a[d1.ex.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46614a[d1.in.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46614a[d1.cm.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46614a[d1.mm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46614a[d1.pt.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46614a[d1.pc.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46614a[d1.percent.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: x7.g$a0 */
    public static class a0 extends z {
        @Override // p553x7.C12803g.z, p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "polygon";
        }
    }

    /* JADX INFO: renamed from: x7.g$a1 */
    public static abstract class a1 extends y0 {

        /* JADX INFO: renamed from: o */
        public List<p> f46615o;

        /* JADX INFO: renamed from: p */
        public List<p> f46616p;

        /* JADX INFO: renamed from: q */
        public List<p> f46617q;

        /* JADX INFO: renamed from: r */
        public List<p> f46618r;
    }

    /* JADX INFO: renamed from: x7.g$b0 */
    public static class b0 extends l {

        /* JADX INFO: renamed from: o */
        public p f46623o;

        /* JADX INFO: renamed from: p */
        public p f46624p;

        /* JADX INFO: renamed from: q */
        public p f46625q;

        /* JADX INFO: renamed from: r */
        public p f46626r;

        /* JADX INFO: renamed from: s */
        public p f46627s;

        /* JADX INFO: renamed from: t */
        public p f46628t;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "rect";
        }
    }

    /* JADX INFO: renamed from: x7.g$b1 */
    public interface b1 {
    }

    /* JADX INFO: renamed from: x7.g$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public p f46629a;

        /* JADX INFO: renamed from: b */
        public p f46630b;

        /* JADX INFO: renamed from: c */
        public p f46631c;

        /* JADX INFO: renamed from: d */
        public p f46632d;

        public c(p pVar, p pVar2, p pVar3, p pVar4) {
            this.f46629a = pVar;
            this.f46630b = pVar2;
            this.f46631c = pVar3;
            this.f46632d = pVar4;
        }
    }

    /* JADX INFO: renamed from: x7.g$c0 */
    public static class c0 extends l0 implements j0 {
        @Override // p553x7.C12803g.j0
        public List<n0> getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // p553x7.C12803g.j0
        /* JADX INFO: renamed from: i */
        public void mo48778i(n0 n0Var) {
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "solidColor";
        }
    }

    /* JADX INFO: renamed from: x7.g$c1 */
    public static class c1 extends n0 implements x0 {

        /* JADX INFO: renamed from: c */
        public String f46633c;

        /* JADX INFO: renamed from: d */
        public b1 f46634d;

        public c1(String str) {
            this.f46633c = str;
        }

        @Override // p553x7.C12803g.x0
        /* JADX INFO: renamed from: d */
        public b1 mo48779d() {
            return this.f46634d;
        }

        public String toString() {
            return "TextChild: '" + this.f46633c + "'";
        }
    }

    /* JADX INFO: renamed from: x7.g$d */
    public static class d extends l {

        /* JADX INFO: renamed from: o */
        public p f46635o;

        /* JADX INFO: renamed from: p */
        public p f46636p;

        /* JADX INFO: renamed from: q */
        public p f46637q;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "circle";
        }
    }

    /* JADX INFO: renamed from: x7.g$d0 */
    public static class d0 extends l0 implements j0 {

        /* JADX INFO: renamed from: h */
        public Float f46638h;

        @Override // p553x7.C12803g.j0
        public List<n0> getChildren() {
            return Collections.EMPTY_LIST;
        }

        @Override // p553x7.C12803g.j0
        /* JADX INFO: renamed from: i */
        public void mo48778i(n0 n0Var) {
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "stop";
        }
    }

    /* JADX INFO: renamed from: x7.g$d1 */
    public enum d1 {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    /* JADX INFO: renamed from: x7.g$e */
    public static class e extends m implements t {

        /* JADX INFO: renamed from: p */
        public Boolean f46649p;

        @Override // p553x7.C12803g.m, p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "clipPath";
        }
    }

    /* JADX INFO: renamed from: x7.g$e0 */
    public static class e0 implements Cloneable {

        /* JADX INFO: renamed from: A */
        public Boolean f46650A;

        /* JADX INFO: renamed from: B */
        public Boolean f46651B;

        /* JADX INFO: renamed from: C */
        public o0 f46652C;

        /* JADX INFO: renamed from: D */
        public Float f46653D;

        /* JADX INFO: renamed from: E */
        public String f46654E;

        /* JADX INFO: renamed from: F */
        public a f46655F;

        /* JADX INFO: renamed from: G */
        public String f46656G;

        /* JADX INFO: renamed from: H */
        public o0 f46657H;

        /* JADX INFO: renamed from: I */
        public Float f46658I;

        /* JADX INFO: renamed from: J */
        public o0 f46659J;

        /* JADX INFO: renamed from: K */
        public Float f46660K;

        /* JADX INFO: renamed from: L */
        public i f46661L;

        /* JADX INFO: renamed from: M */
        public e f46662M;

        /* JADX INFO: renamed from: a */
        public long f46663a = 0;

        /* JADX INFO: renamed from: b */
        public o0 f46664b;

        /* JADX INFO: renamed from: c */
        public a f46665c;

        /* JADX INFO: renamed from: d */
        public Float f46666d;

        /* JADX INFO: renamed from: e */
        public o0 f46667e;

        /* JADX INFO: renamed from: f */
        public Float f46668f;

        /* JADX INFO: renamed from: g */
        public p f46669g;

        /* JADX INFO: renamed from: h */
        public c f46670h;

        /* JADX INFO: renamed from: i */
        public d f46671i;

        /* JADX INFO: renamed from: j */
        public Float f46672j;

        /* JADX INFO: renamed from: k */
        public p[] f46673k;

        /* JADX INFO: renamed from: l */
        public p f46674l;

        /* JADX INFO: renamed from: m */
        public Float f46675m;

        /* JADX INFO: renamed from: n */
        public f f46676n;

        /* JADX INFO: renamed from: o */
        public List<String> f46677o;

        /* JADX INFO: renamed from: p */
        public p f46678p;

        /* JADX INFO: renamed from: q */
        public Integer f46679q;

        /* JADX INFO: renamed from: r */
        public b f46680r;

        /* JADX INFO: renamed from: s */
        public g f46681s;

        /* JADX INFO: renamed from: t */
        public h f46682t;

        /* JADX INFO: renamed from: u */
        public f f46683u;

        /* JADX INFO: renamed from: v */
        public Boolean f46684v;

        /* JADX INFO: renamed from: w */
        public c f46685w;

        /* JADX INFO: renamed from: x */
        public String f46686x;

        /* JADX INFO: renamed from: y */
        public String f46687y;

        /* JADX INFO: renamed from: z */
        public String f46688z;

        /* JADX INFO: renamed from: x7.g$e0$a */
        public enum a {
            NonZero,
            EvenOdd
        }

        /* JADX INFO: renamed from: x7.g$e0$b */
        public enum b {
            Normal,
            Italic,
            Oblique
        }

        /* JADX INFO: renamed from: x7.g$e0$c */
        public enum c {
            Butt,
            Round,
            Square
        }

        /* JADX INFO: renamed from: x7.g$e0$d */
        public enum d {
            Miter,
            Round,
            Bevel
        }

        /* JADX INFO: renamed from: x7.g$e0$e */
        public enum e {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        /* JADX INFO: renamed from: x7.g$e0$f */
        public enum f {
            Start,
            Middle,
            End
        }

        /* JADX INFO: renamed from: x7.g$e0$g */
        public enum g {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        /* JADX INFO: renamed from: x7.g$e0$h */
        public enum h {
            LTR,
            RTL
        }

        /* JADX INFO: renamed from: x7.g$e0$i */
        public enum i {
            None,
            NonScalingStroke
        }

        /* JADX INFO: renamed from: a */
        public static e0 m48780a() {
            e0 e0Var = new e0();
            e0Var.f46663a = -1L;
            f fVar = f.f46729b;
            e0Var.f46664b = fVar;
            a aVar = a.NonZero;
            e0Var.f46665c = aVar;
            Float fValueOf = Float.valueOf(1.0f);
            e0Var.f46666d = fValueOf;
            e0Var.f46667e = null;
            e0Var.f46668f = fValueOf;
            e0Var.f46669g = new p(1.0f);
            e0Var.f46670h = c.Butt;
            e0Var.f46671i = d.Miter;
            e0Var.f46672j = Float.valueOf(4.0f);
            e0Var.f46673k = null;
            e0Var.f46674l = new p(0.0f);
            e0Var.f46675m = fValueOf;
            e0Var.f46676n = fVar;
            e0Var.f46677o = null;
            e0Var.f46678p = new p(12.0f, d1.pt);
            e0Var.f46679q = 400;
            e0Var.f46680r = b.Normal;
            e0Var.f46681s = g.None;
            e0Var.f46682t = h.LTR;
            e0Var.f46683u = f.Start;
            Boolean bool = Boolean.TRUE;
            e0Var.f46684v = bool;
            e0Var.f46685w = null;
            e0Var.f46686x = null;
            e0Var.f46687y = null;
            e0Var.f46688z = null;
            e0Var.f46650A = bool;
            e0Var.f46651B = bool;
            e0Var.f46652C = fVar;
            e0Var.f46653D = fValueOf;
            e0Var.f46654E = null;
            e0Var.f46655F = aVar;
            e0Var.f46656G = null;
            e0Var.f46657H = null;
            e0Var.f46658I = fValueOf;
            e0Var.f46659J = null;
            e0Var.f46660K = fValueOf;
            e0Var.f46661L = i.None;
            e0Var.f46662M = e.auto;
            return e0Var;
        }

        /* JADX INFO: renamed from: b */
        public void m48781b(boolean z10) {
            Float fValueOf = Float.valueOf(1.0f);
            Boolean bool = Boolean.TRUE;
            this.f46650A = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f46684v = bool;
            this.f46685w = null;
            this.f46654E = null;
            this.f46675m = fValueOf;
            this.f46652C = f.f46729b;
            this.f46653D = fValueOf;
            this.f46656G = null;
            this.f46657H = null;
            this.f46658I = fValueOf;
            this.f46659J = null;
            this.f46660K = fValueOf;
            this.f46661L = i.None;
        }

        public Object clone() {
            e0 e0Var = (e0) super.clone();
            p[] pVarArr = this.f46673k;
            if (pVarArr != null) {
                e0Var.f46673k = (p[]) pVarArr.clone();
            }
            return e0Var;
        }
    }

    /* JADX INFO: renamed from: x7.g$e1 */
    public static class e1 extends m {

        /* JADX INFO: renamed from: p */
        public String f46724p;

        /* JADX INFO: renamed from: q */
        public p f46725q;

        /* JADX INFO: renamed from: r */
        public p f46726r;

        /* JADX INFO: renamed from: s */
        public p f46727s;

        /* JADX INFO: renamed from: t */
        public p f46728t;

        @Override // p553x7.C12803g.m, p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "use";
        }
    }

    /* JADX INFO: renamed from: x7.g$f */
    public static class f extends o0 {

        /* JADX INFO: renamed from: b */
        public static final f f46729b = new f(-16777216);

        /* JADX INFO: renamed from: c */
        public static final f f46730c = new f(0);

        /* JADX INFO: renamed from: a */
        public int f46731a;

        public f(int i10) {
            this.f46731a = i10;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.f46731a));
        }
    }

    /* JADX INFO: renamed from: x7.g$f0 */
    public static class f0 extends r0 {

        /* JADX INFO: renamed from: q */
        public p f46732q;

        /* JADX INFO: renamed from: r */
        public p f46733r;

        /* JADX INFO: renamed from: s */
        public p f46734s;

        /* JADX INFO: renamed from: t */
        public p f46735t;

        /* JADX INFO: renamed from: u */
        public String f46736u;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "svg";
        }
    }

    /* JADX INFO: renamed from: x7.g$f1 */
    public static class f1 extends r0 implements t {
        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "view";
        }
    }

    /* JADX INFO: renamed from: x7.g$g */
    public static class g extends o0 {

        /* JADX INFO: renamed from: a */
        public static g f46737a = new g();

        /* JADX INFO: renamed from: a */
        public static g m48782a() {
            return f46737a;
        }
    }

    /* JADX INFO: renamed from: x7.g$g0 */
    public interface g0 {
        /* JADX INFO: renamed from: a */
        Set<String> mo48783a();

        /* JADX INFO: renamed from: b */
        String mo48784b();

        /* JADX INFO: renamed from: c */
        void mo48785c(Set<String> set);

        /* JADX INFO: renamed from: e */
        void mo48786e(Set<String> set);

        /* JADX INFO: renamed from: f */
        Set<String> mo48787f();

        /* JADX INFO: renamed from: g */
        void mo48788g(Set<String> set);

        /* JADX INFO: renamed from: h */
        void mo48789h(Set<String> set);

        /* JADX INFO: renamed from: j */
        void mo48790j(String str);

        /* JADX INFO: renamed from: l */
        Set<String> mo48791l();

        /* JADX INFO: renamed from: m */
        Set<String> mo48792m();
    }

    /* JADX INFO: renamed from: x7.g$h */
    public static class h extends m implements t {
        @Override // p553x7.C12803g.m, p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "defs";
        }
    }

    /* JADX INFO: renamed from: x7.g$h0 */
    public static abstract class h0 extends k0 implements j0, g0 {

        /* JADX INFO: renamed from: i */
        public List<n0> f46738i = new ArrayList();

        /* JADX INFO: renamed from: j */
        public Set<String> f46739j = null;

        /* JADX INFO: renamed from: k */
        public String f46740k = null;

        /* JADX INFO: renamed from: l */
        public Set<String> f46741l = null;

        /* JADX INFO: renamed from: m */
        public Set<String> f46742m = null;

        /* JADX INFO: renamed from: n */
        public Set<String> f46743n = null;

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: a */
        public Set<String> mo48783a() {
            return null;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: b */
        public String mo48784b() {
            return this.f46740k;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: c */
        public void mo48785c(Set<String> set) {
            this.f46743n = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: e */
        public void mo48786e(Set<String> set) {
            this.f46739j = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: f */
        public Set<String> mo48787f() {
            return this.f46739j;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: g */
        public void mo48788g(Set<String> set) {
            this.f46741l = set;
        }

        @Override // p553x7.C12803g.j0
        public List<n0> getChildren() {
            return this.f46738i;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: h */
        public void mo48789h(Set<String> set) {
            this.f46742m = set;
        }

        @Override // p553x7.C12803g.j0
        /* JADX INFO: renamed from: i */
        public void mo48778i(n0 n0Var) {
            this.f46738i.add(n0Var);
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: j */
        public void mo48790j(String str) {
            this.f46740k = str;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: l */
        public Set<String> mo48791l() {
            return this.f46742m;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: m */
        public Set<String> mo48792m() {
            return this.f46743n;
        }
    }

    /* JADX INFO: renamed from: x7.g$i */
    public static class i extends l {

        /* JADX INFO: renamed from: o */
        public p f46744o;

        /* JADX INFO: renamed from: p */
        public p f46745p;

        /* JADX INFO: renamed from: q */
        public p f46746q;

        /* JADX INFO: renamed from: r */
        public p f46747r;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "ellipse";
        }
    }

    /* JADX INFO: renamed from: x7.g$i0 */
    public static abstract class i0 extends k0 implements g0 {

        /* JADX INFO: renamed from: i */
        public Set<String> f46748i = null;

        /* JADX INFO: renamed from: j */
        public String f46749j = null;

        /* JADX INFO: renamed from: k */
        public Set<String> f46750k = null;

        /* JADX INFO: renamed from: l */
        public Set<String> f46751l = null;

        /* JADX INFO: renamed from: m */
        public Set<String> f46752m = null;

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: a */
        public Set<String> mo48783a() {
            return this.f46750k;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: b */
        public String mo48784b() {
            return this.f46749j;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: c */
        public void mo48785c(Set<String> set) {
            this.f46752m = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: e */
        public void mo48786e(Set<String> set) {
            this.f46748i = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: f */
        public Set<String> mo48787f() {
            return this.f46748i;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: g */
        public void mo48788g(Set<String> set) {
            this.f46750k = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: h */
        public void mo48789h(Set<String> set) {
            this.f46751l = set;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: j */
        public void mo48790j(String str) {
            this.f46749j = str;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: l */
        public Set<String> mo48791l() {
            return this.f46751l;
        }

        @Override // p553x7.C12803g.g0
        /* JADX INFO: renamed from: m */
        public Set<String> mo48792m() {
            return this.f46752m;
        }
    }

    /* JADX INFO: renamed from: x7.g$j */
    public static abstract class j extends l0 implements j0 {

        /* JADX INFO: renamed from: h */
        public List<n0> f46753h = new ArrayList();

        /* JADX INFO: renamed from: i */
        public Boolean f46754i;

        /* JADX INFO: renamed from: j */
        public Matrix f46755j;

        /* JADX INFO: renamed from: k */
        public k f46756k;

        /* JADX INFO: renamed from: l */
        public String f46757l;

        @Override // p553x7.C12803g.j0
        public List<n0> getChildren() {
            return this.f46753h;
        }

        @Override // p553x7.C12803g.j0
        /* JADX INFO: renamed from: i */
        public void mo48778i(n0 n0Var) throws C12806j {
            if (n0Var instanceof d0) {
                this.f46753h.add(n0Var);
                return;
            }
            throw new C12806j("Gradient elements cannot contain " + n0Var + " elements.");
        }
    }

    /* JADX INFO: renamed from: x7.g$j0 */
    public interface j0 {
        List<n0> getChildren();

        /* JADX INFO: renamed from: i */
        void mo48778i(n0 n0Var);
    }

    /* JADX INFO: renamed from: x7.g$k */
    public enum k {
        pad,
        reflect,
        repeat
    }

    /* JADX INFO: renamed from: x7.g$k0 */
    public static abstract class k0 extends l0 {

        /* JADX INFO: renamed from: h */
        public b f46762h = null;
    }

    /* JADX INFO: renamed from: x7.g$l */
    public static abstract class l extends i0 implements n {

        /* JADX INFO: renamed from: n */
        public Matrix f46763n;

        @Override // p553x7.C12803g.n
        /* JADX INFO: renamed from: k */
        public void mo48793k(Matrix matrix) {
            this.f46763n = matrix;
        }
    }

    /* JADX INFO: renamed from: x7.g$l0 */
    public static abstract class l0 extends n0 {

        /* JADX INFO: renamed from: c */
        public String f46764c = null;

        /* JADX INFO: renamed from: d */
        public Boolean f46765d = null;

        /* JADX INFO: renamed from: e */
        public e0 f46766e = null;

        /* JADX INFO: renamed from: f */
        public e0 f46767f = null;

        /* JADX INFO: renamed from: g */
        public List<String> f46768g = null;

        public String toString() {
            return mo48772n();
        }
    }

    /* JADX INFO: renamed from: x7.g$m */
    public static class m extends h0 implements n {

        /* JADX INFO: renamed from: o */
        public Matrix f46769o;

        @Override // p553x7.C12803g.n
        /* JADX INFO: renamed from: k */
        public void mo48793k(Matrix matrix) {
            this.f46769o = matrix;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "group";
        }
    }

    /* JADX INFO: renamed from: x7.g$m0 */
    public static class m0 extends j {

        /* JADX INFO: renamed from: m */
        public p f46770m;

        /* JADX INFO: renamed from: n */
        public p f46771n;

        /* JADX INFO: renamed from: o */
        public p f46772o;

        /* JADX INFO: renamed from: p */
        public p f46773p;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "linearGradient";
        }
    }

    /* JADX INFO: renamed from: x7.g$n */
    public interface n {
        /* JADX INFO: renamed from: k */
        void mo48793k(Matrix matrix);
    }

    /* JADX INFO: renamed from: x7.g$n0 */
    public static class n0 {

        /* JADX INFO: renamed from: a */
        public C12803g f46774a;

        /* JADX INFO: renamed from: b */
        public j0 f46775b;

        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return BuildConfig.FLAVOR;
        }
    }

    /* JADX INFO: renamed from: x7.g$o */
    public static class o extends p0 implements n {

        /* JADX INFO: renamed from: p */
        public String f46776p;

        /* JADX INFO: renamed from: q */
        public p f46777q;

        /* JADX INFO: renamed from: r */
        public p f46778r;

        /* JADX INFO: renamed from: s */
        public p f46779s;

        /* JADX INFO: renamed from: t */
        public p f46780t;

        /* JADX INFO: renamed from: u */
        public Matrix f46781u;

        @Override // p553x7.C12803g.n
        /* JADX INFO: renamed from: k */
        public void mo48793k(Matrix matrix) {
            this.f46781u = matrix;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "image";
        }
    }

    /* JADX INFO: renamed from: x7.g$o0 */
    public static abstract class o0 implements Cloneable {
    }

    /* JADX INFO: renamed from: x7.g$p0 */
    public static abstract class p0 extends h0 {

        /* JADX INFO: renamed from: o */
        public C12801e f46784o = null;
    }

    /* JADX INFO: renamed from: x7.g$q */
    public static class q extends l {

        /* JADX INFO: renamed from: o */
        public p f46785o;

        /* JADX INFO: renamed from: p */
        public p f46786p;

        /* JADX INFO: renamed from: q */
        public p f46787q;

        /* JADX INFO: renamed from: r */
        public p f46788r;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "line";
        }
    }

    /* JADX INFO: renamed from: x7.g$q0 */
    public static class q0 extends j {

        /* JADX INFO: renamed from: m */
        public p f46789m;

        /* JADX INFO: renamed from: n */
        public p f46790n;

        /* JADX INFO: renamed from: o */
        public p f46791o;

        /* JADX INFO: renamed from: p */
        public p f46792p;

        /* JADX INFO: renamed from: q */
        public p f46793q;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "radialGradient";
        }
    }

    /* JADX INFO: renamed from: x7.g$r */
    public static class r extends r0 implements t {

        /* JADX INFO: renamed from: q */
        public boolean f46794q;

        /* JADX INFO: renamed from: r */
        public p f46795r;

        /* JADX INFO: renamed from: s */
        public p f46796s;

        /* JADX INFO: renamed from: t */
        public p f46797t;

        /* JADX INFO: renamed from: u */
        public p f46798u;

        /* JADX INFO: renamed from: v */
        public Float f46799v;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "marker";
        }
    }

    /* JADX INFO: renamed from: x7.g$r0 */
    public static abstract class r0 extends p0 {

        /* JADX INFO: renamed from: p */
        public b f46800p;
    }

    /* JADX INFO: renamed from: x7.g$s */
    public static class s extends h0 implements t {

        /* JADX INFO: renamed from: o */
        public Boolean f46801o;

        /* JADX INFO: renamed from: p */
        public Boolean f46802p;

        /* JADX INFO: renamed from: q */
        public p f46803q;

        /* JADX INFO: renamed from: r */
        public p f46804r;

        /* JADX INFO: renamed from: s */
        public p f46805s;

        /* JADX INFO: renamed from: t */
        public p f46806t;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "mask";
        }
    }

    /* JADX INFO: renamed from: x7.g$s0 */
    public static class s0 extends m {
        @Override // p553x7.C12803g.m, p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "switch";
        }
    }

    /* JADX INFO: renamed from: x7.g$t */
    public interface t {
    }

    /* JADX INFO: renamed from: x7.g$t0 */
    public static class t0 extends r0 implements t {
        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "symbol";
        }
    }

    /* JADX INFO: renamed from: x7.g$u */
    public static class u extends o0 {

        /* JADX INFO: renamed from: a */
        public String f46807a;

        /* JADX INFO: renamed from: b */
        public o0 f46808b;

        public u(String str, o0 o0Var) {
            this.f46807a = str;
            this.f46808b = o0Var;
        }

        public String toString() {
            return this.f46807a + " " + this.f46808b;
        }
    }

    /* JADX INFO: renamed from: x7.g$u0 */
    public static class u0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o */
        public String f46809o;

        /* JADX INFO: renamed from: p */
        public b1 f46810p;

        @Override // p553x7.C12803g.x0
        /* JADX INFO: renamed from: d */
        public b1 mo48779d() {
            return this.f46810p;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "tref";
        }

        /* JADX INFO: renamed from: o */
        public void m48802o(b1 b1Var) {
            this.f46810p = b1Var;
        }
    }

    /* JADX INFO: renamed from: x7.g$v */
    public static class v extends l {

        /* JADX INFO: renamed from: o */
        public w f46811o;

        /* JADX INFO: renamed from: p */
        public Float f46812p;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "path";
        }
    }

    /* JADX INFO: renamed from: x7.g$v0 */
    public static class v0 extends a1 implements x0 {

        /* JADX INFO: renamed from: s */
        public b1 f46813s;

        @Override // p553x7.C12803g.x0
        /* JADX INFO: renamed from: d */
        public b1 mo48779d() {
            return this.f46813s;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "tspan";
        }

        /* JADX INFO: renamed from: o */
        public void m48803o(b1 b1Var) {
            this.f46813s = b1Var;
        }
    }

    /* JADX INFO: renamed from: x7.g$w */
    public static class w implements x {

        /* JADX INFO: renamed from: b */
        public int f46815b = 0;

        /* JADX INFO: renamed from: d */
        public int f46817d = 0;

        /* JADX INFO: renamed from: a */
        public byte[] f46814a = new byte[8];

        /* JADX INFO: renamed from: c */
        public float[] f46816c = new float[16];

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: a */
        public void mo48804a(float f10, float f11, float f12, float f13) {
            m48809f((byte) 3);
            m48810g(4);
            float[] fArr = this.f46816c;
            int i10 = this.f46817d;
            int i11 = i10 + 1;
            this.f46817d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f46817d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f46817d = i13;
            fArr[i12] = f12;
            this.f46817d = i10 + 4;
            fArr[i13] = f13;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: b */
        public void mo48805b(float f10, float f11) {
            m48809f((byte) 0);
            m48810g(2);
            float[] fArr = this.f46816c;
            int i10 = this.f46817d;
            int i11 = i10 + 1;
            this.f46817d = i11;
            fArr[i10] = f10;
            this.f46817d = i10 + 2;
            fArr[i11] = f11;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: c */
        public void mo48806c(float f10, float f11, float f12, float f13, float f14, float f15) {
            m48809f((byte) 2);
            m48810g(6);
            float[] fArr = this.f46816c;
            int i10 = this.f46817d;
            int i11 = i10 + 1;
            this.f46817d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f46817d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f46817d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f46817d = i14;
            fArr[i13] = f13;
            int i15 = i10 + 5;
            this.f46817d = i15;
            fArr[i14] = f14;
            this.f46817d = i10 + 6;
            fArr[i15] = f15;
        }

        @Override // p553x7.C12803g.x
        public void close() {
            m48809f((byte) 8);
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: d */
        public void mo48807d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            m48809f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
            m48810g(5);
            float[] fArr = this.f46816c;
            int i10 = this.f46817d;
            int i11 = i10 + 1;
            this.f46817d = i11;
            fArr[i10] = f10;
            int i12 = i10 + 2;
            this.f46817d = i12;
            fArr[i11] = f11;
            int i13 = i10 + 3;
            this.f46817d = i13;
            fArr[i12] = f12;
            int i14 = i10 + 4;
            this.f46817d = i14;
            fArr[i13] = f13;
            this.f46817d = i10 + 5;
            fArr[i14] = f14;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: e */
        public void mo48808e(float f10, float f11) {
            m48809f((byte) 1);
            m48810g(2);
            float[] fArr = this.f46816c;
            int i10 = this.f46817d;
            int i11 = i10 + 1;
            this.f46817d = i11;
            fArr[i10] = f10;
            this.f46817d = i10 + 2;
            fArr[i11] = f11;
        }

        /* JADX INFO: renamed from: f */
        public final void m48809f(byte b) {
            int i10 = this.f46815b;
            byte[] bArr = this.f46814a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f46814a = bArr2;
            }
            byte[] bArr3 = this.f46814a;
            int i11 = this.f46815b;
            this.f46815b = i11 + 1;
            bArr3[i11] = b;
        }

        /* JADX INFO: renamed from: g */
        public final void m48810g(int i10) {
            float[] fArr = this.f46816c;
            if (fArr.length < this.f46817d + i10) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f46816c = fArr2;
            }
        }

        /* JADX INFO: renamed from: h */
        public void m48811h(x xVar) {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f46815b; i11++) {
                byte b = this.f46814a[i11];
                if (b == 0) {
                    float[] fArr = this.f46816c;
                    int i12 = i10 + 1;
                    float f10 = fArr[i10];
                    i10 += 2;
                    xVar.mo48805b(f10, fArr[i12]);
                } else if (b == 1) {
                    float[] fArr2 = this.f46816c;
                    int i13 = i10 + 1;
                    float f11 = fArr2[i10];
                    i10 += 2;
                    xVar.mo48808e(f11, fArr2[i13]);
                } else if (b == 2) {
                    float[] fArr3 = this.f46816c;
                    xVar.mo48806c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                    i10 += 6;
                } else if (b == 3) {
                    float[] fArr4 = this.f46816c;
                    float f12 = fArr4[i10];
                    float f13 = fArr4[i10 + 1];
                    int i14 = i10 + 3;
                    float f14 = fArr4[i10 + 2];
                    i10 += 4;
                    xVar.mo48804a(f12, f13, f14, fArr4[i14]);
                } else if (b != 8) {
                    boolean z10 = (b & 2) != 0;
                    boolean z11 = (b & 1) != 0;
                    float[] fArr5 = this.f46816c;
                    xVar.mo48807d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                    i10 += 5;
                } else {
                    xVar.close();
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public boolean m48812i() {
            return this.f46815b == 0;
        }
    }

    /* JADX INFO: renamed from: x7.g$w0 */
    public static class w0 extends a1 implements b1, n {

        /* JADX INFO: renamed from: s */
        public Matrix f46818s;

        @Override // p553x7.C12803g.n
        /* JADX INFO: renamed from: k */
        public void mo48793k(Matrix matrix) {
            this.f46818s = matrix;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return Text.type;
        }
    }

    /* JADX INFO: renamed from: x7.g$x */
    public interface x {
        /* JADX INFO: renamed from: a */
        void mo48804a(float f10, float f11, float f12, float f13);

        /* JADX INFO: renamed from: b */
        void mo48805b(float f10, float f11);

        /* JADX INFO: renamed from: c */
        void mo48806c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        /* JADX INFO: renamed from: d */
        void mo48807d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        /* JADX INFO: renamed from: e */
        void mo48808e(float f10, float f11);
    }

    /* JADX INFO: renamed from: x7.g$x0 */
    public interface x0 {
        /* JADX INFO: renamed from: d */
        b1 mo48779d();
    }

    /* JADX INFO: renamed from: x7.g$y */
    public static class y extends r0 implements t {

        /* JADX INFO: renamed from: q */
        public Boolean f46819q;

        /* JADX INFO: renamed from: r */
        public Boolean f46820r;

        /* JADX INFO: renamed from: s */
        public Matrix f46821s;

        /* JADX INFO: renamed from: t */
        public p f46822t;

        /* JADX INFO: renamed from: u */
        public p f46823u;

        /* JADX INFO: renamed from: v */
        public p f46824v;

        /* JADX INFO: renamed from: w */
        public p f46825w;

        /* JADX INFO: renamed from: x */
        public String f46826x;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "pattern";
        }
    }

    /* JADX INFO: renamed from: x7.g$y0 */
    public static abstract class y0 extends h0 {
        @Override // p553x7.C12803g.h0, p553x7.C12803g.j0
        /* JADX INFO: renamed from: i */
        public void mo48778i(n0 n0Var) throws C12806j {
            if (n0Var instanceof x0) {
                this.f46738i.add(n0Var);
                return;
            }
            throw new C12806j("Text content elements cannot contain " + n0Var + " elements.");
        }
    }

    /* JADX INFO: renamed from: x7.g$z */
    public static class z extends l {

        /* JADX INFO: renamed from: o */
        public float[] f46827o;

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "polyline";
        }
    }

    /* JADX INFO: renamed from: x7.g$z0 */
    public static class z0 extends y0 implements x0 {

        /* JADX INFO: renamed from: o */
        public String f46828o;

        /* JADX INFO: renamed from: p */
        public p f46829p;

        /* JADX INFO: renamed from: q */
        public b1 f46830q;

        @Override // p553x7.C12803g.x0
        /* JADX INFO: renamed from: d */
        public b1 mo48779d() {
            return this.f46830q;
        }

        @Override // p553x7.C12803g.n0
        /* JADX INFO: renamed from: n */
        public String mo48772n() {
            return "textPath";
        }

        /* JADX INFO: renamed from: o */
        public void m48813o(b1 b1Var) {
            this.f46830q = b1Var;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C12805i m48750k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C12803g m48751l(InputStream inputStream) {
        return new C12807k().m49038z(inputStream, f46607g);
    }

    /* JADX INFO: renamed from: a */
    public void m48752a(C12798b.r rVar) {
        this.f46612e.m48720b(rVar);
    }

    /* JADX INFO: renamed from: b */
    public void m48753b() {
        this.f46612e.m48723e(C12798b.u.RenderOptions);
    }

    /* JADX INFO: renamed from: c */
    public final String m48754c(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", BuildConfig.FLAVOR).replace("\\A", "\n");
    }

    /* JADX INFO: renamed from: d */
    public List<C12798b.p> m48755d() {
        return this.f46612e.m48721c();
    }

    /* JADX INFO: renamed from: e */
    public final b m48756e(float f10) {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        d1 d1Var4;
        float fM48795b;
        d1 d1Var5;
        f0 f0Var = this.f46608a;
        p pVar = f0Var.f46734s;
        p pVar2 = f0Var.f46735t;
        if (pVar == null || pVar.m48801l() || (d1Var = pVar.f46783b) == (d1Var2 = d1.percent) || d1Var == (d1Var3 = d1.em) || d1Var == (d1Var4 = d1.ex)) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fM48795b2 = pVar.m48795b(f10);
        if (pVar2 == null) {
            b bVar = this.f46608a.f46800p;
            fM48795b = bVar != null ? (bVar.f46622d * fM48795b2) / bVar.f46621c : fM48795b2;
        } else {
            if (pVar2.m48801l() || (d1Var5 = pVar2.f46783b) == d1Var2 || d1Var5 == d1Var3 || d1Var5 == d1Var4) {
                return new b(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fM48795b = pVar2.m48795b(f10);
        }
        return new b(0.0f, 0.0f, fM48795b2, fM48795b);
    }

    /* JADX INFO: renamed from: f */
    public float m48757f() {
        if (this.f46608a != null) {
            return m48756e(this.f46611d).f46622d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX INFO: renamed from: g */
    public RectF m48758g() {
        f0 f0Var = this.f46608a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        b bVar = f0Var.f46800p;
        if (bVar == null) {
            return null;
        }
        return bVar.m48776d();
    }

    /* JADX INFO: renamed from: h */
    public float m48759h() {
        if (this.f46608a != null) {
            return m48756e(this.f46611d).f46621c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* JADX INFO: renamed from: i */
    public l0 m48760i(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f46608a.f46764c)) {
            return this.f46608a;
        }
        if (this.f46613f.containsKey(str)) {
            return this.f46613f.get(str);
        }
        l0 l0VarM48761j = m48761j(this.f46608a, str);
        this.f46613f.put(str, l0VarM48761j);
        return l0VarM48761j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final l0 m48761j(j0 j0Var, String str) {
        l0 l0VarM48761j;
        l0 l0Var = (l0) j0Var;
        if (str.equals(l0Var.f46764c)) {
            return l0Var;
        }
        for (Object obj : j0Var.getChildren()) {
            if (obj instanceof l0) {
                l0 l0Var2 = (l0) obj;
                if (str.equals(l0Var2.f46764c)) {
                    return l0Var2;
                }
                if ((obj instanceof j0) && (l0VarM48761j = m48761j((j0) obj, str)) != null) {
                    return l0VarM48761j;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public f0 m48762m() {
        return this.f46608a;
    }

    /* JADX INFO: renamed from: n */
    public boolean m48763n() {
        return !this.f46612e.m48722d();
    }

    /* JADX INFO: renamed from: o */
    public void m48764o(Canvas canvas, C12802f c12802f) {
        if (c12802f == null) {
            c12802f = new C12802f();
        }
        if (!c12802f.m48748g()) {
            c12802f.m48749h(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new C12804h(canvas, this.f46611d).m48842G0(this, c12802f);
    }

    /* JADX INFO: renamed from: p */
    public n0 m48765p(String str) {
        if (str == null) {
            return null;
        }
        String strM48754c = m48754c(str);
        if (strM48754c.length() <= 1 || !strM48754c.startsWith("#")) {
            return null;
        }
        return m48760i(strM48754c.substring(1));
    }

    /* JADX INFO: renamed from: q */
    public void m48766q(String str) {
        this.f46610c = str;
    }

    /* JADX INFO: renamed from: r */
    public void m48767r(String str) {
        f0 f0Var = this.f46608a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f46735t = C12807k.m48957o0(str);
    }

    /* JADX INFO: renamed from: s */
    public void m48768s(float f10, float f11, float f12, float f13) {
        f0 f0Var = this.f46608a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f46800p = new b(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: t */
    public void m48769t(String str) {
        f0 f0Var = this.f46608a;
        if (f0Var == null) {
            throw new IllegalArgumentException("SVG document is empty");
        }
        f0Var.f46734s = C12807k.m48957o0(str);
    }

    /* JADX INFO: renamed from: u */
    public void m48770u(f0 f0Var) {
        this.f46608a = f0Var;
    }

    /* JADX INFO: renamed from: v */
    public void m48771v(String str) {
        this.f46609b = str;
    }

    /* JADX INFO: renamed from: x7.g$p */
    public static class p implements Cloneable {

        /* JADX INFO: renamed from: a */
        public float f46782a;

        /* JADX INFO: renamed from: b */
        public d1 f46783b;

        public p(float f10, d1 d1Var) {
            this.f46782a = f10;
            this.f46783b = d1Var;
        }

        /* JADX INFO: renamed from: a */
        public float m48794a() {
            return this.f46782a;
        }

        /* JADX INFO: renamed from: b */
        public float m48795b(float f10) {
            int i10 = a.f46614a[this.f46783b.ordinal()];
            if (i10 == 1) {
                return this.f46782a;
            }
            switch (i10) {
                case 4:
                    return this.f46782a * f10;
                case 5:
                    return (this.f46782a * f10) / 2.54f;
                case 6:
                    return (this.f46782a * f10) / 25.4f;
                case 7:
                    return (this.f46782a * f10) / 72.0f;
                case 8:
                    return (this.f46782a * f10) / 6.0f;
                default:
                    return this.f46782a;
            }
        }

        /* JADX INFO: renamed from: c */
        public float m48796c(C12804h c12804h) {
            if (this.f46783b != d1.percent) {
                return m48798f(c12804h);
            }
            b bVarM48865S = c12804h.m48865S();
            if (bVarM48865S == null) {
                return this.f46782a;
            }
            float f10 = bVarM48865S.f46621c;
            float f11 = bVarM48865S.f46622d;
            if (f10 == f11) {
                return (this.f46782a * f10) / 100.0f;
            }
            return (this.f46782a * ((float) (Math.sqrt((f10 * f10) + (f11 * f11)) / 1.414213562373095d))) / 100.0f;
        }

        /* JADX INFO: renamed from: e */
        public float m48797e(C12804h c12804h, float f10) {
            return this.f46783b == d1.percent ? (this.f46782a * f10) / 100.0f : m48798f(c12804h);
        }

        /* JADX INFO: renamed from: f */
        public float m48798f(C12804h c12804h) {
            switch (a.f46614a[this.f46783b.ordinal()]) {
                case 1:
                    return this.f46782a;
                case 2:
                    return this.f46782a * c12804h.m48861Q();
                case 3:
                    return this.f46782a * c12804h.m48863R();
                case 4:
                    return this.f46782a * c12804h.m48867T();
                case 5:
                    return (this.f46782a * c12804h.m48867T()) / 2.54f;
                case 6:
                    return (this.f46782a * c12804h.m48867T()) / 25.4f;
                case 7:
                    return (this.f46782a * c12804h.m48867T()) / 72.0f;
                case 8:
                    return (this.f46782a * c12804h.m48867T()) / 6.0f;
                case 9:
                    b bVarM48865S = c12804h.m48865S();
                    return bVarM48865S == null ? this.f46782a : (this.f46782a * bVarM48865S.f46621c) / 100.0f;
                default:
                    return this.f46782a;
            }
        }

        /* JADX INFO: renamed from: i */
        public float m48799i(C12804h c12804h) {
            if (this.f46783b != d1.percent) {
                return m48798f(c12804h);
            }
            b bVarM48865S = c12804h.m48865S();
            return bVarM48865S == null ? this.f46782a : (this.f46782a * bVarM48865S.f46622d) / 100.0f;
        }

        /* JADX INFO: renamed from: k */
        public boolean m48800k() {
            return this.f46782a < 0.0f;
        }

        /* JADX INFO: renamed from: l */
        public boolean m48801l() {
            return this.f46782a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f46782a) + this.f46783b;
        }

        public p(float f10) {
            this.f46782a = f10;
            this.f46783b = d1.px;
        }
    }

    /* JADX INFO: renamed from: x7.g$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public float f46619a;

        /* JADX INFO: renamed from: b */
        public float f46620b;

        /* JADX INFO: renamed from: c */
        public float f46621c;

        /* JADX INFO: renamed from: d */
        public float f46622d;

        public b(float f10, float f11, float f12, float f13) {
            this.f46619a = f10;
            this.f46620b = f11;
            this.f46621c = f12;
            this.f46622d = f13;
        }

        /* JADX INFO: renamed from: a */
        public static b m48773a(float f10, float f11, float f12, float f13) {
            return new b(f10, f11, f12 - f10, f13 - f11);
        }

        /* JADX INFO: renamed from: b */
        public float m48774b() {
            return this.f46619a + this.f46621c;
        }

        /* JADX INFO: renamed from: c */
        public float m48775c() {
            return this.f46620b + this.f46622d;
        }

        /* JADX INFO: renamed from: d */
        public RectF m48776d() {
            return new RectF(this.f46619a, this.f46620b, m48774b(), m48775c());
        }

        /* JADX INFO: renamed from: e */
        public void m48777e(b bVar) {
            float f10 = bVar.f46619a;
            if (f10 < this.f46619a) {
                this.f46619a = f10;
            }
            float f11 = bVar.f46620b;
            if (f11 < this.f46620b) {
                this.f46620b = f11;
            }
            if (bVar.m48774b() > m48774b()) {
                this.f46621c = bVar.m48774b() - this.f46619a;
            }
            if (bVar.m48775c() > m48775c()) {
                this.f46622d = bVar.m48775c() - this.f46620b;
            }
        }

        public String toString() {
            return "[" + this.f46619a + " " + this.f46620b + " " + this.f46621c + " " + this.f46622d + "]";
        }

        public b(b bVar) {
            this.f46619a = bVar.f46619a;
            this.f46620b = bVar.f46620b;
            this.f46621c = bVar.f46621c;
            this.f46622d = bVar.f46622d;
        }
    }
}
