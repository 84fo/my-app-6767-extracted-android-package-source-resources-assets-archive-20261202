package p495v2;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.graphics.C0351k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p299n2.C8588e;
import p325o5.C9090a;
import p519w1.C12404i;

/* JADX INFO: renamed from: v2.d */
/* JADX INFO: loaded from: classes.dex */
public class C11968d {

    /* JADX INFO: renamed from: a */
    public static final C12404i<c, ProviderInfo> f43903a = new C12404i<>(2);

    /* JADX INFO: renamed from: b */
    public static final Comparator<byte[]> f43904b = new Comparator() { // from class: v2.c
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C11968d.m46396a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: renamed from: v2.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        static a m46403a(Context context, Uri uri) {
            return new b(context, uri);
        }

        /* JADX INFO: renamed from: b */
        Cursor mo46404b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: renamed from: v2.d$b */
    public static class b implements a {

        /* JADX INFO: renamed from: a */
        public final ContentProviderClient f43905a;

        public b(Context context, Uri uri) {
            this.f43905a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p495v2.C11968d.a
        /* JADX INFO: renamed from: b */
        public Cursor mo46404b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f43905a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e10) {
                Log.w("FontsProvider", "Unable to query the content provider", e10);
                return null;
            }
        }

        @Override // p495v2.C11968d.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f43905a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* JADX INFO: renamed from: v2.d$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f43906a;

        /* JADX INFO: renamed from: b */
        public String f43907b;

        /* JADX INFO: renamed from: c */
        public List<List<byte[]>> f43908c;

        public c(String str, String str2, List<List<byte[]>> list) {
            this.f43906a = str;
            this.f43907b = str2;
            this.f43908c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Objects.equals(this.f43906a, cVar.f43906a) && Objects.equals(this.f43907b, cVar.f43907b) && Objects.equals(this.f43908c, cVar.f43908c);
        }

        public int hashCode() {
            return Objects.hash(this.f43906a, this.f43907b, this.f43908c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m46396a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static List<byte[]> m46397b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m46398c(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static List<List<byte[]>> m46399d(C11969e c11969e, Resources resources) {
        return c11969e.m46406b() != null ? c11969e.m46406b() : C8588e.m35346c(resources, c11969e.m46407c());
    }

    /* JADX INFO: renamed from: e */
    public static C11971g.a m46400e(Context context, List<C11969e> list, CancellationSignal cancellationSignal) {
        String strM46412h;
        Typeface typefaceM1988h;
        C9090a.m37189c("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                C11969e c11969e = list.get(i10);
                if (Build.VERSION.SDK_INT < 31 || (typefaceM1988h = C0351k.m1988h((strM46412h = c11969e.m46412h()))) == null || C0351k.m1990j(typefaceM1988h) == null) {
                    ProviderInfo providerInfoM46401f = m46401f(context.getPackageManager(), c11969e, context.getResources());
                    if (providerInfoM46401f == null) {
                        return C11971g.a.m46428b(1, null);
                    }
                    arrayList.add(m46402g(context, c11969e, providerInfoM46401f.authority, cancellationSignal));
                } else {
                    arrayList.add(new C11971g.b[]{new C11971g.b(strM46412h, c11969e.m46413i())});
                }
            }
            return C11971g.a.m46427a(0, arrayList);
        } finally {
            C9090a.m37192f();
        }
    }

    /* JADX INFO: renamed from: f */
    public static ProviderInfo m46401f(PackageManager packageManager, C11969e c11969e, Resources resources) {
        C9090a.m37189c("FontProvider.getProvider");
        try {
            List<List<byte[]>> listM46399d = m46399d(c11969e, resources);
            c cVar = new c(c11969e.m46409e(), c11969e.m46410f(), listM46399d);
            ProviderInfo providerInfoM47891d = f43903a.m47891d(cVar);
            if (providerInfoM47891d != null) {
                C9090a.m37192f();
                return providerInfoM47891d;
            }
            String strM46409e = c11969e.m46409e();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM46409e, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strM46409e);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(c11969e.m46410f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strM46409e + ", but package was not " + c11969e.m46410f());
            }
            List<byte[]> listM46397b = m46397b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listM46397b, f43904b);
            for (int i10 = 0; i10 < listM46399d.size(); i10++) {
                ArrayList arrayList = new ArrayList(listM46399d.get(i10));
                Collections.sort(arrayList, f43904b);
                if (m46398c(listM46397b, arrayList)) {
                    f43903a.m47892e(cVar, providerInfoResolveContentProvider);
                    C9090a.m37192f();
                    return providerInfoResolveContentProvider;
                }
            }
            C9090a.m37192f();
            return null;
        } catch (Throwable th2) {
            C9090a.m37192f();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [v2.d$a] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX INFO: renamed from: g */
    public static C11971g.b[] m46402g(Context context, C11969e c11969e, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        a aVar;
        boolean z10;
        C9090a.m37189c("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            a aVarM46403a = a.m46403a(context, uriBuild);
            Cursor cursorMo46404b = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                C9090a.m37189c("ContentQueryWrapper.query");
                try {
                    try {
                        cursorMo46404b = aVarM46403a.mo46404b(uriBuild, strArr, "query = ?", new String[]{c11969e.m46411g()}, null, cancellationSignal);
                        C9090a.m37192f();
                        if (cursorMo46404b == null || cursorMo46404b.getCount() <= 0) {
                            aVar = aVarM46403a;
                        } else {
                            int columnIndex = cursorMo46404b.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorMo46404b.getColumnIndex("_id");
                            int columnIndex3 = cursorMo46404b.getColumnIndex("file_id");
                            int columnIndex4 = cursorMo46404b.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorMo46404b.getColumnIndex("font_weight");
                            int columnIndex6 = cursorMo46404b.getColumnIndex("font_italic");
                            while (cursorMo46404b.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorMo46404b.getInt(columnIndex) : 0;
                                int i11 = columnIndex4 != -1 ? cursorMo46404b.getInt(columnIndex4) : 0;
                                Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorMo46404b.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorMo46404b.getLong(columnIndex3));
                                int i12 = columnIndex5 != -1 ? cursorMo46404b.getInt(columnIndex5) : 400;
                                if (columnIndex6 != -1) {
                                    z10 = true;
                                    if (cursorMo46404b.getInt(columnIndex6) != 1) {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                arrayList2.add(C11971g.b.m46433a(uriWithAppendedId, i11, i12, z10, i10));
                                aVarM46403a = aVarM46403a;
                            }
                            aVar = aVarM46403a;
                            arrayList = arrayList2;
                        }
                        if (cursorMo46404b != null) {
                            cursorMo46404b.close();
                        }
                        aVar.close();
                        return (C11971g.b[]) arrayList.toArray(new C11971g.b[0]);
                    } finally {
                        C9090a.m37192f();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r16 = context;
                    if (cursorMo46404b != null) {
                        cursorMo46404b.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r16 = aVarM46403a;
            }
        } catch (Throwable th4) {
            C9090a.m37192f();
            throw th4;
        }
    }
}
