package p144g0;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.InterfaceC0298d;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p002a1.C0052a;
import p002a1.C0054c;
import p002a1.C0055d;
import p184i0.AbstractC6377b;
import p233k0.ImageFormatFeature;
import p282m0.AbstractC7759k0;
import p282m0.AbstractC7763l1;
import p282m0.C7738d0;
import p282m0.InterfaceC7733b1;
import p282m0.InterfaceC7735c0;
import p297n0.AbstractC8548t3;
import p297n0.C8455c3;
import p297n0.C8463e;
import p297n0.C8478g2;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.EnumC8553u3;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8490i2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8496j2;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8525p0;
import p297n0.InterfaceC8533q3;
import p297n0.InterfaceC8562w2;
import p353p0.C9819a0;
import p353p0.C9821c;
import p353p0.C9823e;
import p353p0.C9844z;
import p372q0.C10212c;
import p404r0.C10577n;
import p433s0.C10863k;
import p433s0.C10867o;
import p433s0.InterfaceC10861i;
import p433s0.InterfaceC10869q;
import p446t.InterfaceC11160a;
import p493v0.C11954b;
import p518w0.C12391b;
import p549x2.C12778g;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: g0.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C5507f1 extends AbstractC5576w2 {

    /* JADX INFO: renamed from: E */
    public static final c f21564E = new c();

    /* JADX INFO: renamed from: F */
    public static final C11954b f21565F = new C11954b();

    /* JADX INFO: renamed from: A */
    public C7738d0 f21566A;

    /* JADX INFO: renamed from: B */
    public InterfaceC7733b1 f21567B;

    /* JADX INFO: renamed from: C */
    public C8523o3.c f21568C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC7735c0 f21569D;

    /* JADX INFO: renamed from: s */
    public final InterfaceC8496j2.a f21570s;

    /* JADX INFO: renamed from: t */
    public final int f21571t;

    /* JADX INFO: renamed from: u */
    public final AtomicReference<Integer> f21572u;

    /* JADX INFO: renamed from: v */
    public final int f21573v;

    /* JADX INFO: renamed from: w */
    public int f21574w;

    /* JADX INFO: renamed from: x */
    public Rational f21575x;

    /* JADX INFO: renamed from: y */
    public C10863k f21576y;

    /* JADX INFO: renamed from: z */
    public C8523o3.b f21577z;

    /* JADX INFO: renamed from: g0.f1$a */
    public class a implements InterfaceC7735c0 {
        public a() {
        }

        @Override // p282m0.InterfaceC7735c0
        /* JADX INFO: renamed from: a */
        public InterfaceFutureC10017x<Void> mo25122a(List<C8506l1> list) {
            return C5507f1.this.m25106S0(list);
        }

        @Override // p282m0.InterfaceC7735c0
        /* JADX INFO: renamed from: b */
        public void mo25123b() {
            C5507f1.this.m25098K0();
        }

        @Override // p282m0.InterfaceC7735c0
        /* JADX INFO: renamed from: c */
        public void mo25124c() {
            C5507f1.this.m25110W0();
        }
    }

    /* JADX INFO: renamed from: g0.f1$b */
    public static final class b implements InterfaceC8492i4.b<C5507f1, C8478g2, b>, InterfaceC8490i2.a<b> {

        /* JADX INFO: renamed from: a */
        public final C8567x2 f21579a;

        public b() {
            this(C8567x2.m35219k0());
        }

        /* JADX INFO: renamed from: g */
        public static b m25125g(InterfaceC8516n1 interfaceC8516n1) {
            return new b(C8567x2.m35220l0(interfaceC8516n1));
        }

        @Override // p144g0.InterfaceC5530l0
        /* JADX INFO: renamed from: a */
        public InterfaceC8562w2 mo6136a() {
            return this.f21579a;
        }

        /* JADX INFO: renamed from: f */
        public C5507f1 m25126f() {
            Integer numValueOf = Integer.valueOf(Barcode.FORMAT_QR_CODE);
            Integer num = (Integer) mo6136a().mo34744h(C8478g2.f32396T, null);
            if (num != null) {
                mo6136a().mo35187G(InterfaceC8484h2.f32425j, num);
            } else if (C5507f1.m25080E0(mo6136a())) {
                mo6136a().mo35187G(InterfaceC8484h2.f32425j, 32);
            } else if (C5507f1.m25081F0(mo6136a())) {
                mo6136a().mo35187G(InterfaceC8484h2.f32425j, 32);
                mo6136a().mo35187G(InterfaceC8484h2.f32426k, numValueOf);
            } else if (C5507f1.m25082G0(mo6136a())) {
                mo6136a().mo35187G(InterfaceC8484h2.f32425j, 4101);
                mo6136a().mo35187G(InterfaceC8484h2.f32427l, C5526k0.f21668c);
            } else {
                mo6136a().mo35187G(InterfaceC8484h2.f32425j, numValueOf);
            }
            C8478g2 c8478g2Mo6140e = mo6140e();
            InterfaceC8490i2.m34896Y(c8478g2Mo6140e);
            C5507f1 c5507f1 = new C5507f1(c8478g2Mo6140e);
            Size size = (Size) mo6136a().mo34744h(InterfaceC8490i2.f32448q, null);
            if (size != null) {
                c5507f1.m25100M0(new Rational(size.getWidth(), size.getHeight()));
            }
            C12778g.m48588h((Executor) mo6136a().mo34744h(InterfaceC10861i.f40256L, C10212c.m40917d()), "The IO executor can't be null");
            InterfaceC8562w2 interfaceC8562w2Mo6136a = mo6136a();
            InterfaceC8516n1.a<Integer> aVar = C8478g2.f32394R;
            if (interfaceC8562w2Mo6136a.mo34737a(aVar)) {
                Integer num2 = (Integer) mo6136a().mo34741e(aVar);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3 && mo6136a().mo34744h(C8478g2.f32403a0, null) == null) {
                    throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
                }
            }
            return c5507f1;
        }

        @Override // p297n0.InterfaceC8492i4.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C8478g2 mo6140e() {
            return new C8478g2(C8455c3.m34736j0(this.f21579a));
        }

        /* JADX INFO: renamed from: i */
        public b m25128i(int i10) {
            mo6136a().mo35187G(C8478g2.f32393Q, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m25129j(InterfaceC8498j4.b bVar) {
            mo6136a().mo35187G(InterfaceC8492i4.f32464G, bVar);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m25130k(C5526k0 c5526k0) {
            mo6136a().mo35187G(InterfaceC8484h2.f32427l, c5526k0);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m25131l(Executor executor) {
            mo6136a().mo35187G(InterfaceC10861i.f40256L, executor);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m25132m(int i10) {
            mo6136a().mo35187G(C8478g2.f32397U, Integer.valueOf(i10));
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b mo22810b(C0054c c0054c) {
            mo6136a().mo35187G(InterfaceC8490i2.f32452u, c0054c);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m25134o(EnumC8553u3 enumC8553u3) {
            mo6136a().mo35187G(InterfaceC8492i4.f32468K, enumC8553u3);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public b m25135p(int i10) {
            mo6136a().mo35187G(InterfaceC8492i4.f32458A, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: q */
        public b m25136q(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo6136a().mo35187G(InterfaceC8490i2.f32444m, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: r */
        public b m25137r(Class<C5507f1> cls) {
            mo6136a().mo35187G(InterfaceC10869q.f40280N, cls);
            if (mo6136a().mo34744h(InterfaceC10869q.f40279M, null) == null) {
                m25138s(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: s */
        public b m25138s(String str) {
            mo6136a().mo35187G(InterfaceC10869q.f40279M, str);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        @Deprecated
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo22812d(Size size) {
            mo6136a().mo35187G(InterfaceC8490i2.f32448q, size);
            return this;
        }

        @Override // p297n0.InterfaceC8490i2.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo22811c(int i10) {
            mo6136a().mo35187G(InterfaceC8490i2.f32445n, Integer.valueOf(i10));
            return this;
        }

        public b(C8567x2 c8567x2) {
            this.f21579a = c8567x2;
            Class cls = (Class) c8567x2.mo34744h(InterfaceC10869q.f40280N, null);
            if (cls == null || cls.equals(C5507f1.class)) {
                m25129j(InterfaceC8498j4.b.IMAGE_CAPTURE);
                m25137r(C5507f1.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: g0.f1$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final EnumC8553u3 f21580a;

        /* JADX INFO: renamed from: b */
        public static final C0054c f21581b;

        /* JADX INFO: renamed from: c */
        public static final C8478g2 f21582c;

        /* JADX INFO: renamed from: d */
        public static final C5526k0 f21583d;

        static {
            EnumC8553u3 enumC8553u3 = EnumC8553u3.STILL_CAPTURE;
            f21580a = enumC8553u3;
            C0054c c0054cM116a = new C0054c.a().m118d(C0052a.f98c).m120f(C0055d.f110c).m116a();
            f21581b = c0054cM116a;
            C5526k0 c5526k0 = C5526k0.f21669d;
            f21583d = c5526k0;
            f21582c = new b().m25135p(4).m25134o(enumC8553u3).m25136q(0).mo22810b(c0054cM116a).m25132m(0).m25130k(c5526k0).mo6140e();
        }

        /* JADX INFO: renamed from: a */
        public C8478g2 m25141a() {
            return f21582c;
        }
    }

    /* JADX INFO: renamed from: g0.f1$d */
    public static class d implements InterfaceC5511g1 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC5561t f21584a;

        public d(InterfaceC5561t interfaceC5561t) {
            this.f21584a = interfaceC5561t;
        }

        @Override // p144g0.InterfaceC5511g1
        /* JADX INFO: renamed from: a */
        public Set<Integer> mo25142a() {
            Set<Integer> setM25143b = m25143b();
            if (setM25143b != null) {
                return setM25143b;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(0);
            if (m25145d()) {
                hashSet.add(1);
            }
            if (m25144c()) {
                hashSet.add(2);
                hashSet.add(3);
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: b */
        public final Set<Integer> m25143b() {
            InterfaceC5561t interfaceC5561t = this.f21584a;
            HashSet hashSet = null;
            if (!(interfaceC5561t instanceof C8463e)) {
                return null;
            }
            InterfaceC8516n1 interfaceC8516n1Mo34942a = ((C8463e) interfaceC5561t).m34782C().m34851k().mo34942a(InterfaceC8498j4.b.IMAGE_CAPTURE, 1);
            if (interfaceC8516n1Mo34942a != null) {
                InterfaceC8516n1.a<List<Pair<Integer, Size[]>>> aVar = InterfaceC8490i2.f32451t;
                if (interfaceC8516n1Mo34942a.mo34737a(aVar)) {
                    hashSet = new HashSet();
                    hashSet.add(0);
                    Iterator it = ((List) interfaceC8516n1Mo34942a.mo34741e(aVar)).iterator();
                    while (it.hasNext()) {
                        if (((Integer) ((Pair) it.next()).first).intValue() == 4101) {
                            hashSet.add(1);
                            break;
                        }
                    }
                }
            }
            return hashSet;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m25144c() {
            InterfaceC5561t interfaceC5561t = this.f21584a;
            if (!(interfaceC5561t instanceof InterfaceC8520o0)) {
                return false;
            }
            InterfaceC8520o0 interfaceC8520o0 = (InterfaceC8520o0) interfaceC5561t;
            if (interfaceC8520o0.mo34765n().contains(3)) {
                return interfaceC8520o0.mo34756a().contains(32);
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m25145d() {
            InterfaceC5561t interfaceC5561t = this.f21584a;
            if (interfaceC5561t instanceof InterfaceC8520o0) {
                return ((InterfaceC8520o0) interfaceC5561t).mo34756a().contains(4101);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: g0.f1$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public boolean f21585a;

        /* JADX INFO: renamed from: b */
        public boolean f21586b = false;

        /* JADX INFO: renamed from: c */
        public boolean f21587c;

        /* JADX INFO: renamed from: d */
        public Location f21588d;

        /* JADX INFO: renamed from: a */
        public Location m25146a() {
            return this.f21588d;
        }

        /* JADX INFO: renamed from: b */
        public boolean m25147b() {
            return this.f21585a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m25148c() {
            return this.f21587c;
        }

        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f21585a + ", mIsReversedVertical=" + this.f21587c + ", mLocation=" + this.f21588d + "}";
        }
    }

    /* JADX INFO: renamed from: g0.f1$f */
    public static abstract class f {
        /* JADX INFO: renamed from: a */
        public abstract void m25149a(int i10);

        /* JADX INFO: renamed from: b */
        public abstract void m25150b();

        /* JADX INFO: renamed from: c */
        public abstract void m25151c(InterfaceC0298d interfaceC0298d);

        /* JADX INFO: renamed from: d */
        public abstract void m25152d(C5515h1 c5515h1);

        /* JADX INFO: renamed from: e */
        public abstract void m25153e(Bitmap bitmap);
    }

    /* JADX INFO: renamed from: g0.f1$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        default void m25154a(int i10) {
        }

        /* JADX INFO: renamed from: b */
        default void m25155b(Bitmap bitmap) {
        }

        /* JADX INFO: renamed from: c */
        default void m25156c() {
        }

        /* JADX INFO: renamed from: d */
        void mo25157d(i iVar);

        /* JADX INFO: renamed from: e */
        void mo25158e(C5515h1 c5515h1);
    }

    /* JADX INFO: renamed from: g0.f1$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final File f21589a;

        /* JADX INFO: renamed from: b */
        public final ContentResolver f21590b;

        /* JADX INFO: renamed from: c */
        public final Uri f21591c;

        /* JADX INFO: renamed from: d */
        public final ContentValues f21592d;

        /* JADX INFO: renamed from: e */
        public final OutputStream f21593e;

        /* JADX INFO: renamed from: f */
        public final e f21594f;

        /* JADX INFO: renamed from: g0.f1$h$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public File f21595a;

            /* JADX INFO: renamed from: b */
            public ContentResolver f21596b;

            /* JADX INFO: renamed from: c */
            public Uri f21597c;

            /* JADX INFO: renamed from: d */
            public ContentValues f21598d;

            /* JADX INFO: renamed from: e */
            public OutputStream f21599e;

            /* JADX INFO: renamed from: f */
            public e f21600f;

            public a(File file) {
                this.f21595a = file;
            }

            /* JADX INFO: renamed from: a */
            public h m25165a() {
                return new h(this.f21595a, this.f21596b, this.f21597c, this.f21598d, this.f21599e, this.f21600f);
            }
        }

        public h(File file, ContentResolver contentResolver, Uri uri, ContentValues contentValues, OutputStream outputStream, e eVar) {
            this.f21589a = file;
            this.f21590b = contentResolver;
            this.f21591c = uri;
            this.f21592d = contentValues;
            this.f21593e = outputStream;
            this.f21594f = eVar == null ? new e() : eVar;
        }

        /* JADX INFO: renamed from: a */
        public ContentResolver m25159a() {
            return this.f21590b;
        }

        /* JADX INFO: renamed from: b */
        public ContentValues m25160b() {
            return this.f21592d;
        }

        /* JADX INFO: renamed from: c */
        public File m25161c() {
            return this.f21589a;
        }

        /* JADX INFO: renamed from: d */
        public e m25162d() {
            return this.f21594f;
        }

        /* JADX INFO: renamed from: e */
        public OutputStream m25163e() {
            return this.f21593e;
        }

        /* JADX INFO: renamed from: f */
        public Uri m25164f() {
            return this.f21591c;
        }

        public String toString() {
            return "OutputFileOptions{mFile=" + this.f21589a + ", mContentResolver=" + this.f21590b + ", mSaveCollection=" + this.f21591c + ", mContentValues=" + this.f21592d + ", mOutputStream=" + this.f21593e + ", mMetadata=" + this.f21594f + "}";
        }
    }

    /* JADX INFO: renamed from: g0.f1$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public final Uri f21601a;

        /* JADX INFO: renamed from: b */
        public final int f21602b;

        public i(Uri uri, int i10) {
            this.f21601a = uri;
            this.f21602b = i10;
        }
    }

    /* JADX INFO: renamed from: g0.f1$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo25166a(long j10, k kVar);

        void clear();
    }

    /* JADX INFO: renamed from: g0.f1$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo25167a();
    }

    public C5507f1(C8478g2 c8478g2) {
        super(c8478g2);
        this.f21570s = new InterfaceC8496j2.a() { // from class: g0.d1
            @Override // p297n0.InterfaceC8496j2.a
            /* JADX INFO: renamed from: a */
            public final void mo25052a(InterfaceC8496j2 interfaceC8496j2) {
                C5507f1.m25084h0(interfaceC8496j2);
            }
        };
        this.f21572u = new AtomicReference<>(null);
        this.f21574w = -1;
        this.f21575x = null;
        this.f21569D = new a();
        C8478g2 c8478g3 = (C8478g2) m25435l();
        if (c8478g3.mo34737a(C8478g2.f32393Q)) {
            this.f21571t = c8478g3.m34838i0();
        } else {
            this.f21571t = 1;
        }
        this.f21573v = c8478g3.m34840k0(0);
        this.f21576y = C10863k.m42844g(c8478g3.m34844o0());
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m25079D0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E0 */
    public static boolean m25080E0(InterfaceC8562w2 interfaceC8562w2) {
        return Objects.equals(interfaceC8562w2.mo34744h(C8478g2.f32397U, null), 2);
    }

    /* JADX INFO: renamed from: F0 */
    public static boolean m25081F0(InterfaceC8562w2 interfaceC8562w2) {
        return Objects.equals(interfaceC8562w2.mo34744h(C8478g2.f32397U, null), 3);
    }

    /* JADX INFO: renamed from: G0 */
    public static boolean m25082G0(InterfaceC8562w2 interfaceC8562w2) {
        return Objects.equals(interfaceC8562w2.mo34744h(C8478g2.f32397U, null), 1);
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ void m25083g0(C5507f1 c5507f1, C8523o3 c8523o3, C8523o3.g gVar) {
        if (c5507f1.m25432i() == null) {
            return;
        }
        c5507f1.f21567B.pause();
        c5507f1.m25114r0(true);
        C8523o3.b bVarM25115s0 = c5507f1.m25115s0(c5507f1.m25434k(), (C8478g2) c5507f1.m25435l(), (AbstractC8548t3) C12778g.m48587g(c5507f1.m25430g()));
        c5507f1.f21577z = bVarM25115s0;
        c5507f1.m25425d0(C5542o0.m25279a(new Object[]{bVarM25115s0.m35045p()}));
        c5507f1.m25413L();
        c5507f1.f21567B.mo31925e();
    }

    /* JADX INFO: renamed from: h0 */
    public static /* synthetic */ void m25084h0(InterfaceC8496j2 interfaceC8496j2) {
        try {
            InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
            try {
                Log.d("ImageCapture", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC0298dMo1454b);
                if (interfaceC0298dMo1454b != null) {
                    interfaceC0298dMo1454b.close();
                }
            } catch (Throwable th2) {
                if (interfaceC0298dMo1454b != null) {
                    try {
                        interfaceC0298dMo1454b.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IllegalStateException e10) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e10);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ Void m25085i0(List list) {
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    private void m25090q0() {
        m25114r0(false);
    }

    /* JADX INFO: renamed from: x0 */
    public static InterfaceC5511g1 m25091x0(InterfaceC5561t interfaceC5561t) {
        return new d(interfaceC5561t);
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC8533q3 m25092A0() {
        return m25432i().mo34796f().m34853w(null);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: B */
    public Set<Integer> mo6107B() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    /* JADX INFO: renamed from: B0 */
    public final Rect m25093B0() {
        Rect rectM25406E = m25406E();
        Size sizeM25431h = m25431h();
        Objects.requireNonNull(sizeM25431h);
        if (rectM25406E != null) {
            return rectM25406E;
        }
        if (!C12391b.m47840i(this.f21575x)) {
            return new Rect(0, 0, sizeM25431h.getWidth(), sizeM25431h.getHeight());
        }
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        int iM25442t = m25442t(interfaceC8525p0M25432i);
        Rational rational = new Rational(this.f21575x.getDenominator(), this.f21575x.getNumerator());
        if (!C9819a0.m39246i(iM25442t)) {
            rational = this.f21575x;
        }
        Rect rectM47832a = C12391b.m47832a(sizeM25431h, rational);
        Objects.requireNonNull(rectM47832a);
        return rectM47832a;
    }

    /* JADX INFO: renamed from: C0 */
    public int m25094C0() {
        return m25405C();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: D */
    public InterfaceC8492i4.b<?, ?, ?> mo6110D(InterfaceC8516n1 interfaceC8516n1) {
        return b.m25125g(interfaceC8516n1);
    }

    /* JADX INFO: renamed from: H0 */
    public boolean m25095H0() {
        return ((Boolean) m25435l().mo34744h(C8478g2.f32405c0, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m25096I0(Map<Integer, List<Size>> map, int i10) {
        return map.containsKey(Integer.valueOf(i10)) && !map.get(Integer.valueOf(i10)).isEmpty();
    }

    /* JADX INFO: renamed from: J0 */
    public final boolean m25097J0() {
        return (m25432i() == null || m25432i().mo34796f().m34853w(null) == null) ? false : true;
    }

    /* JADX INFO: renamed from: K0 */
    public void m25098K0() {
        synchronized (this.f21572u) {
            try {
                if (this.f21572u.get() != null) {
                    return;
                }
                this.f21572u.set(Integer.valueOf(m25119w0()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m25099L0(Executor executor, f fVar, g gVar) {
        C5515h1 c5515h1 = new C5515h1(4, "Not bound to a valid Camera [" + this + "]", null);
        if (gVar == null) {
            throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
        }
        gVar.mo25158e(c5515h1);
    }

    /* JADX INFO: renamed from: M0 */
    public void m25100M0(Rational rational) {
        this.f21575x = rational;
    }

    /* JADX INFO: renamed from: N0 */
    public void m25101N0(int i10) {
        C5555r1.m25289a("ImageCapture", "setFlashMode: flashMode = " + i10);
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException("Invalid flash mode: " + i10);
            }
            if (this.f21576y.getScreenFlash() == null) {
                throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
            }
            if (m25432i() != null && m25117u0() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
        }
        synchronized (this.f21572u) {
            this.f21574w = i10;
            m25109V0();
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: O */
    public void mo6114O() {
        C12778g.m48588h(m25432i(), "Attached camera cannot be null");
        if (m25119w0() == 3 && m25117u0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    /* JADX INFO: renamed from: O0 */
    public void m25102O0(j jVar) {
        this.f21576y = C10863k.m42844g(jVar);
        m25103P0();
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: P */
    public void mo6115P() {
        C5555r1.m25289a("ImageCapture", "onCameraControlReady");
        m25109V0();
        m25103P0();
    }

    /* JADX INFO: renamed from: P0 */
    public final void m25103P0() {
        m25104Q0(this.f21576y);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: Q */
    public InterfaceC8492i4<?> mo6116Q(InterfaceC8520o0 interfaceC8520o0, InterfaceC8492i4.b<?, ?, ?> bVar) {
        Integer numValueOf = Integer.valueOf(Barcode.FORMAT_QR_CODE);
        m25112o0(bVar);
        if (interfaceC8520o0.mo34763l().m34947a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            InterfaceC8562w2 interfaceC8562w2Mo6136a = bVar.mo6136a();
            InterfaceC8516n1.a<Boolean> aVar = C8478g2.f32400X;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(interfaceC8562w2Mo6136a.mo34744h(aVar, bool2))) {
                C5555r1.m25300l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                C5555r1.m25293e("ImageCapture", "Requesting software JPEG due to device quirk.");
                bVar.mo6136a().mo35187G(aVar, bool2);
            }
        }
        boolean zM25116t0 = m25116t0(bVar.mo6136a());
        Integer num = (Integer) bVar.mo6136a().mo34744h(C8478g2.f32396T, null);
        if (num != null) {
            C12778g.m48582b(!m25097J0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, Integer.valueOf(zM25116t0 ? 35 : num.intValue()));
        } else if (m25080E0(bVar.mo6136a())) {
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 32);
        } else if (m25081F0(bVar.mo6136a())) {
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 32);
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32426k, numValueOf);
        } else if (m25082G0(bVar.mo6136a())) {
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 4101);
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32427l, C5526k0.f21668c);
        } else if (zM25116t0) {
            bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 35);
        } else {
            List list = (List) bVar.mo6136a().mo34744h(InterfaceC8490i2.f32451t, null);
            if (list == null || m25079D0(list, Barcode.FORMAT_QR_CODE)) {
                bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, numValueOf);
            } else if (m25079D0(list, 35)) {
                bVar.mo6136a().mo35187G(InterfaceC8484h2.f32425j, 35);
            }
        }
        return bVar.mo6140e();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m25104Q0(j jVar) {
        m25433j().mo34727h(jVar);
    }

    /* JADX INFO: renamed from: R0 */
    public void m25105R0(int i10) {
        int iM25094C0 = m25094C0();
        if (!m25420a0(i10) || this.f21575x == null) {
            return;
        }
        this.f21575x = C12391b.m47838g(Math.abs(C9821c.m39268b(i10) - C9821c.m39268b(iM25094C0)), this.f21575x);
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: S */
    public void mo6118S() {
        m25111k0();
    }

    /* JADX INFO: renamed from: S0 */
    public InterfaceFutureC10017x<Void> m25106S0(List<C8506l1> list) {
        C9844z.m39373b();
        return C10577n.m41853x(m25433j().mo6197f(list, this.f21571t, this.f21573v), new InterfaceC11160a() { // from class: g0.c1
            @Override // p446t.InterfaceC11160a
            public final Object apply(Object obj) {
                return C5507f1.m25085i0((List) obj);
            }
        }, C10212c.m40915b());
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: T */
    public AbstractC8548t3 mo6119T(InterfaceC8516n1 interfaceC8516n1) {
        this.f21577z.m35036g(interfaceC8516n1);
        m25425d0(C5542o0.m25279a(new Object[]{this.f21577z.m35045p()}));
        return m25430g().mo35112i().mo35116d(interfaceC8516n1).mo35113a();
    }

    /* JADX INFO: renamed from: T0 */
    public void m25107T0(final h hVar, final Executor executor, final g gVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            C10212c.m40918e().execute(new Runnable() { // from class: g0.e1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21531a.m25107T0(hVar, executor, gVar);
                }
            });
        } else {
            m25108U0(executor, null, gVar, hVar, null);
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: U */
    public AbstractC8548t3 mo6120U(AbstractC8548t3 abstractC8548t3, AbstractC8548t3 abstractC8548t4) {
        C5555r1.m25289a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + abstractC8548t3 + ", secondaryStreamSpec " + abstractC8548t4);
        C8523o3.b bVarM25115s0 = m25115s0(m25434k(), (C8478g2) m25435l(), abstractC8548t3);
        this.f21577z = bVarM25115s0;
        m25425d0(C5542o0.m25279a(new Object[]{bVarM25115s0.m35045p()}));
        m25411J();
        return abstractC8548t3;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m25108U0(Executor executor, f fVar, g gVar, h hVar, h hVar2) {
        C9844z.m39373b();
        if (m25119w0() == 3 && this.f21576y.getScreenFlash() == null) {
            throw new IllegalArgumentException("A ScreenFlash instance is required for FLASH_MODE_SCREEN but was not found. If value from PreviewView.getScreenFlash() is set to ImageCapture.setScreenFlash(), ensure PreviewView.setScreenFlashWindow() is invoked first.");
        }
        Log.d("ImageCapture", "takePictureInternal");
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        if (interfaceC8525p0M25432i == null || !m25408G()) {
            m25099L0(executor, fVar, gVar);
            return;
        }
        boolean z10 = m25435l().m34859Z() != 0;
        if (z10 && hVar2 == null) {
            throw new IllegalArgumentException("Simultaneous capture RAW and JPEG needs two output file options");
        }
        if (!z10 && hVar2 != null) {
            throw new IllegalArgumentException("Non simultaneous capture cannot have two output file options");
        }
        InterfaceC7733b1 interfaceC7733b1 = this.f21567B;
        Objects.requireNonNull(interfaceC7733b1);
        interfaceC7733b1.mo31922b(AbstractC7763l1.m32005v(executor, fVar, gVar, hVar, hVar2, m25093B0(), m25447y(), m25442t(interfaceC8525p0M25432i), m25120y0(), m25118v0(), z10, this.f21577z.m35047s()));
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: V */
    public void mo6121V() {
        m25111k0();
        m25090q0();
        m25104Q0(null);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m25109V0() {
        synchronized (this.f21572u) {
            try {
                if (this.f21572u.get() != null) {
                    return;
                }
                m25433j().mo34728i(m25119w0());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    public void m25110W0() {
        synchronized (this.f21572u) {
            try {
                Integer andSet = this.f21572u.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != m25119w0()) {
                    m25109V0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m25111k0() {
        this.f21576y.m42847f();
        InterfaceC7733b1 interfaceC7733b1 = this.f21567B;
        if (interfaceC7733b1 != null) {
            interfaceC7733b1.mo31923c();
        }
    }

    @Override // p144g0.AbstractC5576w2
    /* JADX INFO: renamed from: m */
    public InterfaceC8492i4<?> mo6125m(boolean z10, InterfaceC8498j4 interfaceC8498j4) {
        c cVar = f21564E;
        InterfaceC8516n1 interfaceC8516n1Mo34942a = interfaceC8498j4.mo34942a(cVar.m25141a().mo34921X(), m25118v0());
        if (z10) {
            interfaceC8516n1Mo34942a = InterfaceC8516n1.m35002L(interfaceC8516n1Mo34942a, cVar.m25141a());
        }
        if (interfaceC8516n1Mo34942a == null) {
            return null;
        }
        return mo6110D(interfaceC8516n1Mo34942a).mo6140e();
    }

    /* JADX INFO: renamed from: o0 */
    public final void m25112o0(InterfaceC8492i4.b<?, ?, ?> bVar) {
        Set<AbstractC6377b> setM25437o = m25437o();
        if (setM25437o != null) {
            int iM29101f = 0;
            for (AbstractC6377b abstractC6377b : setM25437o) {
                if (abstractC6377b instanceof ImageFormatFeature) {
                    iM29101f = ((ImageFormatFeature) abstractC6377b).getImageCaptureOutputFormat();
                }
            }
            bVar.mo6136a().mo35187G(C8478g2.f32397U, Integer.valueOf(iM29101f));
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final AbstractC7759k0 m25113p0(int i10, Size size) {
        InterfaceC8533q3 interfaceC8533q3M25092A0 = m25092A0();
        if (interfaceC8533q3M25092A0 == null) {
            return null;
        }
        Map<Integer, List<Size>> mapM35094f = interfaceC8533q3M25092A0.m35094f(size);
        ArrayList arrayList = new ArrayList();
        if (m25096I0(mapM35094f, 35)) {
            arrayList.add(35);
        }
        if (m25096I0(mapM35094f, Barcode.FORMAT_QR_CODE)) {
            arrayList.add(Integer.valueOf(Barcode.FORMAT_QR_CODE));
        }
        if (m25096I0(mapM35094f, 4101)) {
            arrayList.add(4101);
        }
        int iMo34819a = !arrayList.isEmpty() ? m25432i().mo34796f().m34847I().mo34819a(i10, arrayList) : 0;
        if (iMo34819a == 0) {
            return null;
        }
        List<Size> list = mapM35094f.get(Integer.valueOf(iMo34819a));
        C0054c c0054c = (C0054c) m25435l().mo34744h(C8478g2.f32404b0, null);
        if (c0054c == null) {
            return AbstractC7759k0.m31991a((Size) Collections.max(list, new C9823e()), iMo34819a);
        }
        Collections.sort(list, new C9823e(true));
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Rect rectMo34760h = interfaceC8525p0M25432i.mo6150k().mo34760h();
        InterfaceC8520o0 interfaceC8520o0Mo6150k = interfaceC8525p0M25432i.mo6150k();
        List<Size> listM42865p = C10867o.m42865p(c0054c, list, null, m25094C0(), new Rational(rectMo34760h.width(), rectMo34760h.height()), interfaceC8520o0Mo6150k.mo6201d(), interfaceC8520o0Mo6150k.mo25311i());
        if (listM42865p.isEmpty()) {
            throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
        }
        return AbstractC7759k0.m31991a(listM42865p.get(0), iMo34819a);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m25114r0(boolean z10) {
        InterfaceC7733b1 interfaceC7733b1;
        Log.d("ImageCapture", "clearPipeline");
        C9844z.m39373b();
        C8523o3.c cVar = this.f21568C;
        if (cVar != null) {
            cVar.m35055b();
            this.f21568C = null;
        }
        C7738d0 c7738d0 = this.f21566A;
        if (c7738d0 != null) {
            c7738d0.m31933a();
            this.f21566A = null;
        }
        if (!z10 && (interfaceC7733b1 = this.f21567B) != null) {
            interfaceC7733b1.mo31923c();
            this.f21567B = null;
        }
        m25433j().mo34725c();
    }

    /* JADX INFO: renamed from: s0 */
    public final C8523o3.b m25115s0(String str, C8478g2 c8478g2, AbstractC8548t3 abstractC8548t3) {
        C9844z.m39373b();
        Log.d("ImageCapture", String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, abstractC8548t3));
        Size sizeMo35109f = abstractC8548t3.mo35109f();
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        Objects.requireNonNull(interfaceC8525p0M25432i);
        boolean z10 = !interfaceC8525p0M25432i.mo6153q();
        if (this.f21566A != null) {
            C12778g.m48589i(z10);
            this.f21566A.m31933a();
        }
        Set<Integer> setMo25142a = m25091x0(m25432i().mo18611d()).mo25142a();
        C12778g.m48582b(setMo25142a.contains(Integer.valueOf(m25121z0())), "The specified output format (" + m25121z0() + ") is not supported by current configuration. Supported output formats: " + setMo25142a);
        CameraCharacteristics cameraCharacteristics = null;
        AbstractC7759k0 abstractC7759k0M25113p0 = m25095H0() ? m25113p0(c8478g2.mo25495p(), sizeMo35109f) : null;
        if (m25432i() != null) {
            try {
                Object objMo34762k = m25432i().mo6150k().mo34762k();
                if (objMo34762k instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objMo34762k;
                }
            } catch (Exception e10) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e10);
            }
        }
        this.f21566A = new C7738d0(c8478g2, sizeMo35109f, cameraCharacteristics, m25436n(), z10, abstractC7759k0M25113p0);
        if (this.f21567B == null) {
            this.f21567B = m25435l().m34926r().mo31929a(this.f21569D);
        }
        this.f21567B.mo31924d(this.f21566A);
        C8523o3.b bVarM31938f = this.f21566A.m31938f(abstractC8548t3.mo35109f());
        bVarM31938f.m35027A(abstractC8548t3.mo35110g());
        if (m25118v0() == 2 && !abstractC8548t3.mo35111h()) {
            m25433j().mo34724b(bVarM31938f);
        }
        if (abstractC8548t3.mo35107d() != null) {
            bVarM31938f.m35036g(abstractC8548t3.mo35107d());
        }
        C8523o3.c cVar = this.f21568C;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: g0.b1
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                C5507f1.m25083g0(this.f21502a, c8523o3, gVar);
            }
        });
        this.f21568C = cVar2;
        bVarM31938f.m35049u(cVar2);
        return bVarM31938f;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m25116t0(InterfaceC8562w2 interfaceC8562w2) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        InterfaceC8516n1.a<Boolean> aVar = C8478g2.f32400X;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(interfaceC8562w2.mo34744h(aVar, bool2))) {
            if (m25097J0()) {
                C5555r1.m25300l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) interfaceC8562w2.mo34744h(C8478g2.f32396T, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                C5555r1.m25300l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                C5555r1.m25300l("ImageCapture", "Unable to support software JPEG. Disabling.");
                interfaceC8562w2.mo35187G(aVar, bool2);
            }
        }
        return z11;
    }

    public String toString() {
        return "ImageCapture:" + m25440r();
    }

    /* JADX INFO: renamed from: u0 */
    public final int m25117u0() {
        InterfaceC8525p0 interfaceC8525p0M25432i = m25432i();
        if (interfaceC8525p0M25432i != null) {
            return interfaceC8525p0M25432i.mo18611d().mo25311i();
        }
        return -1;
    }

    /* JADX INFO: renamed from: v0 */
    public int m25118v0() {
        return this.f21571t;
    }

    /* JADX INFO: renamed from: w0 */
    public int m25119w0() {
        int iM34839j0;
        synchronized (this.f21572u) {
            iM34839j0 = this.f21574w;
            if (iM34839j0 == -1) {
                iM34839j0 = ((C8478g2) m25435l()).m34839j0(2);
            }
        }
        return iM34839j0;
    }

    /* JADX INFO: renamed from: y0 */
    public final int m25120y0() {
        C8478g2 c8478g2 = (C8478g2) m25435l();
        if (c8478g2.mo34737a(C8478g2.f32402Z)) {
            return c8478g2.m34843n0();
        }
        int i10 = this.f21571t;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException("CaptureMode " + this.f21571t + " is invalid");
    }

    /* JADX INFO: renamed from: z0 */
    public int m25121z0() {
        return ((Integer) C12778g.m48587g((Integer) m25435l().mo34744h(C8478g2.f32397U, 0))).intValue();
    }
}
