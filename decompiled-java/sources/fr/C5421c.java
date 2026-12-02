package fr;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0950a2;
import p019av.C0979g1;
import p066d4.C3555a;
import p140fu.C5447c;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.ranges.C7285d;
import su.C11119b;

/* JADX INFO: renamed from: fr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\b\u0010\tJ-\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lfr/c;", "Lfr/a;", "<init>", "()V", "Ljava/io/File;", "file", "Lzt/n;", BuildConfig.FLAVOR, "a", "(Ljava/io/File;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "exifData", "f", "(Ljava/io/File;Ljava/util/Map;)V", "d", "(Ljava/io/File;)Ljava/util/Map;", "Landroid/graphics/BitmapFactory$Options;", "options", BuildConfig.FLAVOR, "reqWidth", "reqHeight", "c", "(Landroid/graphics/BitmapFactory$Options;II)I", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5421c implements InterfaceC5419a {

    /* JADX INFO: renamed from: fr.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.image.RealImageHelper", m26366f = "ImageHelper.kt", m26367l = {21}, m26368m = "resizeAndCompressImageInPlace-gIAlu-s")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f21289t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f21290u;

        /* JADX INFO: renamed from: w */
        public int f21292w;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f21290u = obj;
            this.f21292w |= Integer.MIN_VALUE;
            Object objMo24793a = C5421c.this.mo24793a(null, this);
            return objMo24793a == C5447c.m24843e() ? objMo24793a : C13946n.m52690a(objMo24793a);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C13946n m24795e(C5421c c5421c, File file) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            Map<String, String> mapM24797d = c5421c.m24797d(file);
            String absolutePath = file.getAbsolutePath();
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = c5421c.m24796c(options, 2000, 2000);
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            if (bitmapDecodeFile != null) {
                try {
                    bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            }
            C7713c.m31849a(fileOutputStream, null);
            if (bitmapDecodeFile != null) {
                bitmapDecodeFile.recycle();
            }
            c5421c.m24798f(file, mapM24797d);
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th4) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th4));
        }
        return C13946n.m52690a(objM52691b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // fr.InterfaceC5419a
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo24793a(@NotNull final File file, @NotNull InterfaceC4681b<? super C13946n<Unit>> interfaceC4681b) {
        a aVar;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f21292w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f21292w = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM5580b = aVar.f21290u;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f21292w;
        if (i11 == 0) {
            C13947o.m52701b(objM5580b);
            AbstractC1003l0 abstractC1003l0M5661a = C0979g1.m5661a();
            Function0 function0 = new Function0() { // from class: fr.b
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5421c.m24795e(this.f21287a, file);
                }
            };
            aVar.f21289t = C6015l.m26378a(file);
            aVar.f21292w = 1;
            objM5580b = C0950a2.m5580b(abstractC1003l0M5661a, function0, aVar);
            if (objM5580b == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5580b);
        }
        return ((C13946n) objM5580b).getValue();
    }

    /* JADX INFO: renamed from: c */
    public final int m24796c(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i10 = options.outHeight;
        int i11 = options.outWidth;
        if (i10 > reqHeight || i11 > reqWidth) {
            return Math.min(C11119b.m43761d(i10 / reqHeight), C11119b.m43761d(i11 / reqWidth));
        }
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, String> m24797d(File file) {
        try {
            List listM30218n = C7220p.m30218n("DateTime", "DateTimeDigitized", "ExposureTime", "Flash", "FocalLength", "GPSAltitude", "GPSAltitudeRef", "GPSDateStamp", "GPSLatitude", "GPSLatitudeRef", "GPSLongitude", "GPSLongitudeRef", "GPSProcessingMethod", "GPSTimeStamp", "Make", "Model", "Orientation", "SubSecTime", "WhiteBalance");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                C3555a c3555a = new C3555a(fileInputStream);
                List list = listM30218n;
                LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(obj, c3555a.m18926k((String) obj));
                }
                C7713c.m31849a(fileInputStream, null);
                return linkedHashMap;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C7713c.m31849a(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (IOException unused) {
            return C7211k0.m30117j();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24798f(File file, Map<String, String> exifData) throws Throwable {
        try {
            C3555a c3555a = new C3555a(file.getAbsolutePath());
            Iterator<T> it = exifData.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    c3555a.m18921h0(str, str2);
                }
            }
            c3555a.m18913c0();
        } catch (IOException unused) {
        }
    }
}
