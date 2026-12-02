package p151g7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p289m7.C7892c;
import p289m7.C7896g;
import p411r7.C10630w;
import p440s7.AbstractC10890c;
import p454t7.C11196e;
import p454t7.C11204m;

/* JADX INFO: renamed from: g7.q */
/* JADX INFO: loaded from: classes3.dex */
public class C5748q {

    /* JADX INFO: renamed from: a */
    public static final Map<String, C5753s0<C5732i>> f22749a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final Set<InterfaceC5755t0> f22750b = new HashSet();

    /* JADX INFO: renamed from: c */
    public static final byte[] f22751c = {80, 75, 3, 4};

    /* JADX INFO: renamed from: d */
    public static final byte[] f22752d = {31, -117, 8};

    /* JADX INFO: renamed from: A */
    public static C5753s0<C5732i> m25894A(final Context context, final String str, final String str2) {
        return m25911h(str2, new Callable() { // from class: g7.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C5748q.m25905b(context, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: B */
    public static C5747p0<C5732i> m25895B(Context context, ZipInputStream zipInputStream, String str) {
        return m25896C(context, zipInputStream, str, true);
    }

    /* JADX INFO: renamed from: C */
    public static C5747p0<C5732i> m25896C(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return m25897D(context, zipInputStream, str);
        } finally {
            if (z10) {
                C11204m.m44117c(zipInputStream);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014b A[Catch: IOException -> 0x02b0, TryCatch #4 {IOException -> 0x02b0, blocks: (B:7:0x0019, B:9:0x001f, B:12:0x0028, B:14:0x0034, B:75:0x017b, B:15:0x0039, B:17:0x0045, B:18:0x004a, B:20:0x0056, B:21:0x006f, B:24:0x0079, B:26:0x0081, B:28:0x0089, B:31:0x0093, B:33:0x009b, B:36:0x00a4, B:37:0x00a9, B:39:0x00bb, B:41:0x00dc, B:70:0x0141, B:72:0x014b, B:73:0x0168, B:69:0x0120, B:74:0x016c, B:5:0x000f, B:42:0x00e5, B:53:0x0106, B:68:0x011f, B:67:0x011c, B:64:0x0117, B:43:0x00ea, B:52:0x0103, B:63:0x0116, B:62:0x0113), top: B:131:0x000f, inners: #2 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x014b, please report this as an issue */
    /* JADX INFO: renamed from: D */
    public static C5747p0<C5732i> m25897D(Context context, ZipInputStream zipInputStream, String str) {
        C5732i c5732iM32398a;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            c5732iM32398a = null;
        } else {
            try {
                c5732iM32398a = C7896g.m32397b().m32398a(str);
            } catch (IOException e10) {
                return new C5747p0<>((Throwable) e10);
            }
        }
        if (c5732iM32398a != null) {
            return new C5747p0<>(c5732iM32398a);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        C5732i c5732iM25893b = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase(Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME)) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                c5732iM25893b = m25923t(AbstractC10890c.m43009o(C4751v.m22556c(C4751v.m22563j(zipInputStream))), null, false).m25893b();
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new C5747p0<>((Throwable) new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[Barcode.FORMAT_AZTEC];
                            while (true) {
                                int i10 = zipInputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i10);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                C11196e.m44056c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile);
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (Throwable th6) {
                    C11196e.m44057d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th6);
                    Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        C11196e.m44056c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile2);
                    nextEntry = zipInputStream.getNextEntry();
                }
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (c5732iM25893b == null) {
            return new C5747p0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            C5737k0 c5737k0M25912i = m25912i(c5732iM25893b, (String) entry.getKey());
            if (c5737k0M25912i != null) {
                c5737k0M25912i.m25886g(C11204m.m44127m((Bitmap) entry.getValue(), c5737k0M25912i.m25885f(), c5737k0M25912i.m25883d()));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z10 = false;
            for (C7892c c7892c : c5732iM25893b.m25861g().values()) {
                if (c7892c.m32380a().equals(entry2.getKey())) {
                    c7892c.m32384e((Typeface) entry2.getValue());
                    z10 = true;
                }
            }
            if (!z10) {
                C11196e.m44056c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator<Map.Entry<String, C5737k0>> it = c5732iM25893b.m25864j().entrySet().iterator();
            while (it.hasNext()) {
                C5737k0 value = it.next().getValue();
                if (value == null) {
                    return null;
                }
                String strM25882c = value.m25882c();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (strM25882c.startsWith("data:") && strM25882c.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(strM25882c.substring(strM25882c.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            value.m25886g(C11204m.m44127m(bitmapDecodeByteArray, value.m25885f(), value.m25883d()));
                        }
                    } catch (IllegalArgumentException e11) {
                        C11196e.m44057d("data URL did not have correct base64 format.", e11);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            C7896g.m32397b().m32399c(str, c5732iM25893b);
        }
        return new C5747p0<>(c5732iM25893b);
    }

    /* JADX INFO: renamed from: E */
    public static Boolean m25898E(InterfaceC4726g interfaceC4726g) {
        return m25901H(interfaceC4726g, f22752d);
    }

    /* JADX INFO: renamed from: F */
    public static boolean m25899F(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX INFO: renamed from: G */
    public static Boolean m25900G(InterfaceC4726g interfaceC4726g) {
        return m25901H(interfaceC4726g, f22751c);
    }

    /* JADX INFO: renamed from: H */
    public static Boolean m25901H(InterfaceC4726g interfaceC4726g, byte[] bArr) {
        try {
            InterfaceC4726g interfaceC4726gPeek = interfaceC4726g.peek();
            for (byte b : bArr) {
                if (interfaceC4726gPeek.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            interfaceC4726gPeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            C11196e.m44055b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: I */
    public static void m25902I(boolean z10) {
        ArrayList arrayList = new ArrayList(f22750b);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((InterfaceC5755t0) arrayList.get(i10)).m25942a(z10);
        }
    }

    /* JADX INFO: renamed from: J */
    public static String m25903J(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(m25899F(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25904a(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        Map<String, C5753s0<C5732i>> map = f22749a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m25902I(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C5747p0 m25905b(Context context, String str, String str2) {
        C5747p0<C5732i> c5747p0M41070c = C5724e.m25751j(context).m41070c(context, str, str2);
        if (str2 != null && c5747p0M41070c.m25893b() != null) {
            C7896g.m32397b().m32399c(str2, c5747p0M41070c.m25893b());
        }
        return c5747p0M41070c;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C5747p0 m25906c(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m25928y(context, i10, str);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m25910g(String str, AtomicBoolean atomicBoolean, C5732i c5732i) {
        Map<String, C5753s0<C5732i>> map = f22749a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            m25902I(true);
        }
    }

    /* JADX INFO: renamed from: h */
    public static C5753s0<C5732i> m25911h(final String str, Callable<C5747p0<C5732i>> callable, Runnable runnable) {
        C5732i c5732iM32398a = str == null ? null : C7896g.m32397b().m32398a(str);
        C5753s0<C5732i> c5753s0 = c5732iM32398a != null ? new C5753s0<>(c5732iM32398a) : null;
        if (str != null) {
            Map<String, C5753s0<C5732i>> map = f22749a;
            if (map.containsKey(str)) {
                c5753s0 = map.get(str);
            }
        }
        if (c5753s0 != null) {
            if (runnable != null) {
                runnable.run();
            }
            return c5753s0;
        }
        C5753s0<C5732i> c5753s1 = new C5753s0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c5753s1.m25933d(new InterfaceC5739l0() { // from class: g7.n
                @Override // p151g7.InterfaceC5739l0
                public final void onResult(Object obj) {
                    C5748q.m25910g(str, atomicBoolean, (C5732i) obj);
                }
            });
            c5753s1.m25932c(new InterfaceC5739l0() { // from class: g7.o
                @Override // p151g7.InterfaceC5739l0
                public final void onResult(Object obj) {
                    C5748q.m25904a(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, C5753s0<C5732i>> map2 = f22749a;
                map2.put(str, c5753s1);
                if (map2.size() == 1) {
                    m25902I(false);
                }
            }
        }
        return c5753s1;
    }

    /* JADX INFO: renamed from: i */
    public static C5737k0 m25912i(C5732i c5732i, String str) {
        for (C5737k0 c5737k0 : c5732i.m25864j().values()) {
            if (c5737k0.m25882c().equals(str)) {
                return c5737k0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static C5753s0<C5732i> m25913j(Context context, String str) {
        return m25914k(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: k */
    public static C5753s0<C5732i> m25914k(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m25911h(str2, new Callable() { // from class: g7.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C5748q.m25916m(applicationContext, str, str2);
            }
        }, null);
    }

    /* JADX INFO: renamed from: l */
    public static C5747p0<C5732i> m25915l(Context context, String str) {
        return m25916m(context, str, "asset_" + str);
    }

    /* JADX INFO: renamed from: m */
    public static C5747p0<C5732i> m25916m(Context context, String str, String str2) {
        C5732i c5732iM32398a = str2 == null ? null : C7896g.m32397b().m32398a(str2);
        if (c5732iM32398a != null) {
            return new C5747p0<>(c5732iM32398a);
        }
        try {
            return m25917n(context, context.getAssets().open(str), str2);
        } catch (IOException e10) {
            return new C5747p0<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public static C5747p0<C5732i> m25917n(Context context, InputStream inputStream, String str) {
        C5732i c5732iM32398a = str == null ? null : C7896g.m32397b().m32398a(str);
        if (c5732iM32398a != null) {
            return new C5747p0<>(c5732iM32398a);
        }
        try {
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(C4751v.m22563j(inputStream));
            if (m25900G(interfaceC4726gM22556c).booleanValue()) {
                return m25895B(context, new ZipInputStream(interfaceC4726gM22556c.mo22421x3()), str);
            }
            return m25898E(interfaceC4726gM22556c).booleanValue() ? m25919p(new GZIPInputStream(interfaceC4726gM22556c.mo22421x3()), str) : m25921r(AbstractC10890c.m43009o(interfaceC4726gM22556c), str);
        } catch (IOException e10) {
            return new C5747p0<>((Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public static C5753s0<C5732i> m25918o(final InputStream inputStream, final String str) {
        return m25911h(str, new Callable() { // from class: g7.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C5748q.m25919p(inputStream, str);
            }
        }, new Runnable() { // from class: g7.l
            @Override // java.lang.Runnable
            public final void run() {
                C11204m.m44117c(inputStream);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public static C5747p0<C5732i> m25919p(InputStream inputStream, String str) {
        return m25920q(inputStream, str, true);
    }

    /* JADX INFO: renamed from: q */
    public static C5747p0<C5732i> m25920q(InputStream inputStream, String str, boolean z10) {
        return m25924u(C4751v.m22563j(inputStream), str, z10);
    }

    /* JADX INFO: renamed from: r */
    public static C5747p0<C5732i> m25921r(AbstractC10890c abstractC10890c, String str) {
        return m25922s(abstractC10890c, str, true);
    }

    /* JADX INFO: renamed from: s */
    public static C5747p0<C5732i> m25922s(AbstractC10890c abstractC10890c, String str, boolean z10) {
        return m25923t(abstractC10890c, str, z10);
    }

    /* JADX INFO: renamed from: t */
    public static C5747p0<C5732i> m25923t(AbstractC10890c abstractC10890c, String str, boolean z10) {
        try {
            C5732i c5732iM32398a = str == null ? null : C7896g.m32397b().m32398a(str);
            if (c5732iM32398a != null) {
                return new C5747p0<>(c5732iM32398a);
            }
            C5732i c5732iM41999a = C10630w.m41999a(abstractC10890c);
            if (str != null) {
                C7896g.m32397b().m32399c(str, c5732iM41999a);
            }
            return new C5747p0<>(c5732iM41999a);
        } catch (Exception e10) {
            return new C5747p0<>((Throwable) e10);
        } finally {
            if (z10) {
                C11204m.m44117c(abstractC10890c);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public static C5747p0<C5732i> m25924u(InterfaceC4737l0 interfaceC4737l0, String str, boolean z10) {
        return m25923t(AbstractC10890c.m43009o(C4751v.m22556c(interfaceC4737l0)), str, z10);
    }

    /* JADX INFO: renamed from: v */
    public static C5753s0<C5732i> m25925v(Context context, int i10) {
        return m25926w(context, i10, m25903J(context, i10));
    }

    /* JADX INFO: renamed from: w */
    public static C5753s0<C5732i> m25926w(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m25911h(str, new Callable() { // from class: g7.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C5748q.m25906c(weakReference, applicationContext, i10, str);
            }
        }, null);
    }

    /* JADX INFO: renamed from: x */
    public static C5747p0<C5732i> m25927x(Context context, int i10) {
        return m25928y(context, i10, m25903J(context, i10));
    }

    /* JADX INFO: renamed from: y */
    public static C5747p0<C5732i> m25928y(Context context, int i10, String str) {
        C5732i c5732iM32398a = str == null ? null : C7896g.m32397b().m32398a(str);
        if (c5732iM32398a != null) {
            return new C5747p0<>(c5732iM32398a);
        }
        try {
            InterfaceC4726g interfaceC4726gM22556c = C4751v.m22556c(C4751v.m22563j(context.getResources().openRawResource(i10)));
            if (m25900G(interfaceC4726gM22556c).booleanValue()) {
                return m25895B(context, new ZipInputStream(interfaceC4726gM22556c.mo22421x3()), str);
            }
            if (!m25898E(interfaceC4726gM22556c).booleanValue()) {
                return m25921r(AbstractC10890c.m43009o(interfaceC4726gM22556c), str);
            }
            try {
                return m25919p(new GZIPInputStream(interfaceC4726gM22556c.mo22421x3()), str);
            } catch (IOException e10) {
                return new C5747p0<>((Throwable) e10);
            }
        } catch (Resources.NotFoundException e11) {
            return new C5747p0<>((Throwable) e11);
        }
    }

    /* JADX INFO: renamed from: z */
    public static C5753s0<C5732i> m25929z(Context context, String str) {
        return m25894A(context, str, "url_" + str);
    }
}
