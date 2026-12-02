package p142fw;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4730i;
import p115ew.AbstractC4734k;
import p115ew.C4717b0;
import p115ew.C4732j;
import p115ew.C4751v;
import p115ew.InterfaceC4733j0;
import p115ew.InterfaceC4737l0;
import p634zt.C13941i;
import p634zt.C13951s;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: fw.m */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001<B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010\"\u001a\u00020!2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020!2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020!2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010#J\u0013\u0010*\u001a\u00020)*\u00020\tH\u0002¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0,0\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010,*\u00020/H\u0002¢\u0006\u0004\b0\u00101J!\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010,*\u00020/H\u0002¢\u0006\u0004\b2\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0006\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105R-\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0,0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006="}, m29992d2 = {"Lfw/m;", "Lew/k;", "Ljava/lang/ClassLoader;", "classLoader", BuildConfig.FLAVOR, "indexEagerly", "systemFileSystem", "<init>", "(Ljava/lang/ClassLoader;ZLew/k;)V", "Lew/b0;", "path", "E", "(Lew/b0;)Lew/b0;", "dir", BuildConfig.FLAVOR, "n", "(Lew/b0;)Ljava/util/List;", "file", "Lew/i;", "r", "(Lew/b0;)Lew/i;", "Lew/j;", "p", "(Lew/b0;)Lew/j;", "Lew/l0;", "w", "(Lew/b0;)Lew/l0;", "mustCreate", "Lew/j0;", "u", "(Lew/b0;Z)Lew/j0;", "mustExist", "b", BuildConfig.FLAVOR, "f", "(Lew/b0;Z)V", Payload.SOURCE, "target", "c", "(Lew/b0;Lew/b0;)V", "k", BuildConfig.FLAVOR, "T", "(Lew/b0;)Ljava/lang/String;", "Lkotlin/Pair;", "L", "(Ljava/lang/ClassLoader;)Ljava/util/List;", "Ljava/net/URL;", "N", "(Ljava/net/URL;)Lkotlin/Pair;", "O", "e", "Ljava/lang/ClassLoader;", "Lew/k;", "g", "Lzt/h;", "I", "()Ljava/util/List;", "roots", "h", "a", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5463m extends AbstractC4734k {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C4717b0 f21387i = C4717b0.Companion.m22320e(C4717b0.INSTANCE, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ClassLoader classLoader;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4734k systemFileSystem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h roots;

    /* JADX INFO: renamed from: fw.m$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lfw/m$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/b0;", "base", "d", "(Lew/b0;Lew/b0;)Lew/b0;", "path", BuildConfig.FLAVOR, "c", "(Lew/b0;)Z", "ROOT", "Lew/b0;", "b", "()Lew/b0;", "okio"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C4717b0 m24913b() {
            return C5463m.f21387i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m24914c(C4717b0 path) {
            return !C7318x.m30620C(path.m22311e(), ".class", true);
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C4717b0 m24915d(@NotNull C4717b0 c4717b0, @NotNull C4717b0 base) {
            Intrinsics.checkNotNullParameter(c4717b0, "<this>");
            Intrinsics.checkNotNullParameter(base, "base");
            return m24913b().m22316p(C7318x.m30630M(StringsKt.m30456G0(c4717b0.toString(), base.toString()), '\\', '/', false, 4, null));
        }

        public Companion() {
        }
    }

    public C5463m(@NotNull ClassLoader classLoader, boolean z10, @NotNull AbstractC4734k systemFileSystem) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(systemFileSystem, "systemFileSystem");
        this.classLoader = classLoader;
        this.systemFileSystem = systemFileSystem;
        this.roots = C13941i.m52686a(new Function0() { // from class: fw.k
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5463m.m24903K(this.f21385a);
            }
        });
        if (z10) {
            m24907I().size();
        }
    }

    /* JADX INFO: renamed from: E */
    private final C4717b0 m24902E(C4717b0 path) {
        return f21387i.m22315o(path, true);
    }

    /* JADX INFO: renamed from: K */
    public static final List m24903K(C5463m c5463m) {
        return c5463m.m24908L(c5463m.classLoader);
    }

    /* JADX INFO: renamed from: Q */
    public static final boolean m24904Q(C5465o entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return INSTANCE.m24914c(entry.getCanonicalPath());
    }

    /* JADX INFO: renamed from: I */
    public final List<Pair<AbstractC4734k, C4717b0>> m24907I() {
        return (List) this.roots.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final List<Pair<AbstractC4734k, C4717b0>> m24908L(ClassLoader classLoader) throws IOException {
        Enumeration<URL> resources = classLoader.getResources(BuildConfig.FLAVOR);
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        ArrayList list = Collections.list(resources);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = list.get(i11);
            i11++;
            URL url = (URL) obj;
            Intrinsics.checkNotNull(url);
            Pair<AbstractC4734k, C4717b0> pairM24909N = m24909N(url);
            if (pairM24909N != null) {
                arrayList.add(pairM24909N);
            }
        }
        Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        ArrayList list2 = Collections.list(resources2);
        Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
        ArrayList arrayList2 = new ArrayList();
        int size2 = list2.size();
        while (i10 < size2) {
            Object obj2 = list2.get(i10);
            i10++;
            URL url2 = (URL) obj2;
            Intrinsics.checkNotNull(url2);
            Pair<AbstractC4734k, C4717b0> pairM24910O = m24910O(url2);
            if (pairM24910O != null) {
                arrayList2.add(pairM24910O);
            }
        }
        return CollectionsKt.m30052w0(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: N */
    public final Pair<AbstractC4734k, C4717b0> m24909N(URL url) {
        if (Intrinsics.m30301c(url.getProtocol(), "file")) {
            return C13951s.m52708a(this.systemFileSystem, C4717b0.Companion.m22319d(C4717b0.INSTANCE, new File(url.toURI()), false, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public final Pair<AbstractC4734k, C4717b0> m24910O(URL url) {
        int iT0;
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!C7318x.m30637T(string, "jar:file:", false, 2, null) || (iT0 = StringsKt.m30518t0(string, "!", 0, false, 6, null)) == -1) {
            return null;
        }
        C4717b0.Companion companion = C4717b0.INSTANCE;
        String strSubstring = string.substring(4, iT0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return C13951s.m52708a(C5470t.m24935i(C4717b0.Companion.m22319d(companion, new File(URI.create(strSubstring)), false, 1, null), this.systemFileSystem, new Function1() { // from class: fw.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C5463m.m24904Q((C5465o) obj));
            }
        }), f21387i);
    }

    /* JADX INFO: renamed from: T */
    public final String m24911T(C4717b0 c4717b0) {
        return m24902E(c4717b0).m22314m(f21387i).toString();
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: b */
    public InterfaceC4733j0 mo22505b(@NotNull C4717b0 file, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: c */
    public void mo22506c(@NotNull C4717b0 source, @NotNull C4717b0 target) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        throw new IOException(this + " is read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: f */
    public void mo22509f(@NotNull C4717b0 dir, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        throw new IOException(this + " is read-only");
    }

    @Override // p115ew.AbstractC4734k
    /* JADX INFO: renamed from: k */
    public void mo22511k(@NotNull C4717b0 path, boolean mustExist) throws IOException {
        Intrinsics.checkNotNullParameter(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: n */
    public List<C4717b0> mo22513n(@NotNull C4717b0 dir) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(dir, "dir");
        String strM24911T = m24911T(dir);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair<AbstractC4734k, C4717b0> pair : m24907I()) {
            AbstractC4734k abstractC4734kM29998a = pair.m29998a();
            C4717b0 c4717b0M29999b = pair.m29999b();
            try {
                List<C4717b0> listMo22513n = abstractC4734kM29998a.mo22513n(c4717b0M29999b.m22316p(strM24911T));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMo22513n) {
                    if (INSTANCE.m24914c((C4717b0) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C7222q.m30228u(arrayList, 10));
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    arrayList2.add(INSTANCE.m24915d((C4717b0) obj2, c4717b0M29999b));
                }
                C7229u.m30254z(linkedHashSet, arrayList2);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return CollectionsKt.m30014M0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // p115ew.AbstractC4734k
    @Nullable
    /* JADX INFO: renamed from: p */
    public C4732j mo22515p(@NotNull C4717b0 path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!INSTANCE.m24914c(path)) {
            return null;
        }
        String strM24911T = m24911T(path);
        for (Pair<AbstractC4734k, C4717b0> pair : m24907I()) {
            C4732j c4732jMo22515p = pair.m29998a().mo22515p(pair.m29999b().m22316p(strM24911T));
            if (c4732jMo22515p != null) {
                return c4732jMo22515p;
            }
        }
        return null;
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: r */
    public AbstractC4730i mo22516r(@NotNull C4717b0 file) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!INSTANCE.m24914c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        String strM24911T = m24911T(file);
        for (Pair<AbstractC4734k, C4717b0> pair : m24907I()) {
            try {
                return pair.m29998a().mo22516r(pair.m29999b().m22316p(strM24911T));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: u */
    public InterfaceC4733j0 mo22518u(@NotNull C4717b0 file, boolean mustCreate) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p115ew.AbstractC4734k
    @NotNull
    /* JADX INFO: renamed from: w */
    public InterfaceC4737l0 mo22519w(@NotNull C4717b0 file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!INSTANCE.m24914c(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        C4717b0 c4717b0 = f21387i;
        URL resource = this.classLoader.getResource(C4717b0.m22306q(c4717b0, file, false, 2, null).m22314m(c4717b0).toString());
        if (resource == null) {
            throw new FileNotFoundException("file not found: " + file);
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        return C4751v.m22563j(inputStream);
    }

    public /* synthetic */ C5463m(ClassLoader classLoader, boolean z10, AbstractC4734k abstractC4734k, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(classLoader, z10, (i10 & 4) != 0 ? AbstractC4734k.f19058b : abstractC4734k);
    }
}
