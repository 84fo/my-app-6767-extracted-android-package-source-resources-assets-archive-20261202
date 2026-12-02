package p490uv;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.InquiryField;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p115ew.C4722e;
import p115ew.C4728h;
import p115ew.C4751v;
import p115ew.InterfaceC4726g;
import p115ew.InterfaceC4737l0;
import p317nv.C9056n;
import p638kotlin.Metadata;
import p638kotlin.collections.C7212l;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uv.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0006\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0015"}, m29992d2 = {"Luv/e;", BuildConfig.FLAVOR, "<init>", "()V", "Lew/h;", "name", "a", "(Lew/h;)Lew/h;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "d", "()Ljava/util/Map;", BuildConfig.FLAVOR, "Luv/d;", "b", "[Luv/d;", "c", "()[Luv/d;", "STATIC_HEADER_TABLE", "Ljava/util/Map;", "NAME_TO_FIRST_INDEX", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11924e {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11924e f43682a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C11923d[] STATIC_HEADER_TABLE;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<C4728h, Integer> NAME_TO_FIRST_INDEX;

    static {
        C11924e c11924e = new C11924e();
        f43682a = c11924e;
        C11923d c11923d = new C11923d(C11923d.f43678j, BuildConfig.FLAVOR);
        C4728h c4728h = C11923d.f43675g;
        C11923d c11923d2 = new C11923d(c4728h, "GET");
        C11923d c11923d3 = new C11923d(c4728h, "POST");
        C4728h c4728h2 = C11923d.f43676h;
        C11923d c11923d4 = new C11923d(c4728h2, "/");
        C11923d c11923d5 = new C11923d(c4728h2, "/index.html");
        C4728h c4728h3 = C11923d.f43677i;
        C11923d c11923d6 = new C11923d(c4728h3, "http");
        C11923d c11923d7 = new C11923d(c4728h3, "https");
        C4728h c4728h4 = C11923d.f43674f;
        STATIC_HEADER_TABLE = new C11923d[]{c11923d, c11923d2, c11923d3, c11923d4, c11923d5, c11923d6, c11923d7, new C11923d(c4728h4, "200"), new C11923d(c4728h4, "204"), new C11923d(c4728h4, "206"), new C11923d(c4728h4, "304"), new C11923d(c4728h4, "400"), new C11923d(c4728h4, "404"), new C11923d(c4728h4, "500"), new C11923d("accept-charset", BuildConfig.FLAVOR), new C11923d("accept-encoding", "gzip, deflate"), new C11923d("accept-language", BuildConfig.FLAVOR), new C11923d("accept-ranges", BuildConfig.FLAVOR), new C11923d("accept", BuildConfig.FLAVOR), new C11923d("access-control-allow-origin", BuildConfig.FLAVOR), new C11923d("age", BuildConfig.FLAVOR), new C11923d("allow", BuildConfig.FLAVOR), new C11923d("authorization", BuildConfig.FLAVOR), new C11923d("cache-control", BuildConfig.FLAVOR), new C11923d("content-disposition", BuildConfig.FLAVOR), new C11923d("content-encoding", BuildConfig.FLAVOR), new C11923d("content-language", BuildConfig.FLAVOR), new C11923d("content-length", BuildConfig.FLAVOR), new C11923d("content-location", BuildConfig.FLAVOR), new C11923d("content-range", BuildConfig.FLAVOR), new C11923d("content-type", BuildConfig.FLAVOR), new C11923d("cookie", BuildConfig.FLAVOR), new C11923d(InquiryField.DateField.TYPE, BuildConfig.FLAVOR), new C11923d("etag", BuildConfig.FLAVOR), new C11923d("expect", BuildConfig.FLAVOR), new C11923d("expires", BuildConfig.FLAVOR), new C11923d("from", BuildConfig.FLAVOR), new C11923d("host", BuildConfig.FLAVOR), new C11923d("if-match", BuildConfig.FLAVOR), new C11923d("if-modified-since", BuildConfig.FLAVOR), new C11923d("if-none-match", BuildConfig.FLAVOR), new C11923d("if-range", BuildConfig.FLAVOR), new C11923d("if-unmodified-since", BuildConfig.FLAVOR), new C11923d("last-modified", BuildConfig.FLAVOR), new C11923d("link", BuildConfig.FLAVOR), new C11923d("location", BuildConfig.FLAVOR), new C11923d("max-forwards", BuildConfig.FLAVOR), new C11923d("proxy-authenticate", BuildConfig.FLAVOR), new C11923d("proxy-authorization", BuildConfig.FLAVOR), new C11923d("range", BuildConfig.FLAVOR), new C11923d("referer", BuildConfig.FLAVOR), new C11923d("refresh", BuildConfig.FLAVOR), new C11923d("retry-after", BuildConfig.FLAVOR), new C11923d("server", BuildConfig.FLAVOR), new C11923d("set-cookie", BuildConfig.FLAVOR), new C11923d("strict-transport-security", BuildConfig.FLAVOR), new C11923d("transfer-encoding", BuildConfig.FLAVOR), new C11923d("user-agent", BuildConfig.FLAVOR), new C11923d("vary", BuildConfig.FLAVOR), new C11923d("via", BuildConfig.FLAVOR), new C11923d("www-authenticate", BuildConfig.FLAVOR)};
        NAME_TO_FIRST_INDEX = c11924e.m46113d();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C4728h m46110a(@NotNull C4728h name) throws IOException {
        Intrinsics.checkNotNullParameter(name, "name");
        int iM22450I = name.m22450I();
        for (int i10 = 0; i10 < iM22450I; i10++) {
            byte bM22462k = name.m22462k(i10);
            if (65 <= bM22462k && bM22462k < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.m22456P());
            }
        }
        return name;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<C4728h, Integer> m46111b() {
        return NAME_TO_FIRST_INDEX;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C11923d[] m46112c() {
        return STATIC_HEADER_TABLE;
    }

    /* JADX INFO: renamed from: d */
    public final Map<C4728h, Integer> m46113d() {
        C11923d[] c11923dArr = STATIC_HEADER_TABLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c11923dArr.length, 1.0f);
        int length = c11923dArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            C11923d[] c11923dArr2 = STATIC_HEADER_TABLE;
            if (!linkedHashMap.containsKey(c11923dArr2[i10].name)) {
                linkedHashMap.put(c11923dArr2[i10].name, Integer.valueOf(i10));
            }
        }
        Map<C4728h, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }

    /* JADX INFO: renamed from: uv.e$a */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJ\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001eJ\u000f\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u001eJ\u000f\u0010$\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\n008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00101R\u0014\u0010\u0003\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00104R\u001e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0016\u00108\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010/R\u0016\u00109\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010/R\u0016\u0010:\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010/¨\u0006;"}, m29992d2 = {"Luv/e$a;", BuildConfig.FLAVOR, "Lew/l0;", Payload.SOURCE, BuildConfig.FLAVOR, "headerTableSizeSetting", "maxDynamicTableByteCount", "<init>", "(Lew/l0;II)V", BuildConfig.FLAVOR, "Luv/d;", "e", "()Ljava/util/List;", BuildConfig.FLAVOR, "k", "()V", "firstByte", "prefixMask", "m", "(II)I", "Lew/h;", "j", "()Lew/h;", "a", "b", "bytesToRecover", "d", "(I)I", "index", "l", "(I)V", "c", "p", "q", "nameIndex", "n", "o", "f", "(I)Lew/h;", BuildConfig.FLAVOR, "h", "(I)Z", "entry", "g", "(ILuv/d;)V", "i", "()I", "I", BuildConfig.FLAVOR, "Ljava/util/List;", "headerList", "Lew/g;", "Lew/g;", BuildConfig.FLAVOR, "[Luv/d;", "dynamicTable", "nextHeaderIndex", "headerCount", "dynamicTableByteCount", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<C11923d> headerList;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC4726g source;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public C11923d[] dynamicTable;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int nextHeaderIndex;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int dynamicTableByteCount;

        public a(@NotNull InterfaceC4737l0 source, int i10, int i11) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.headerTableSizeSetting = i10;
            this.maxDynamicTableByteCount = i11;
            this.headerList = new ArrayList();
            this.source = C4751v.m22556c(source);
            C11923d[] c11923dArr = new C11923d[8];
            this.dynamicTable = c11923dArr;
            this.nextHeaderIndex = c11923dArr.length - 1;
        }

        /* JADX INFO: renamed from: a */
        public final void m46114a() {
            int i10 = this.maxDynamicTableByteCount;
            int i11 = this.dynamicTableByteCount;
            if (i10 < i11) {
                if (i10 == 0) {
                    m46115b();
                } else {
                    m46117d(i11 - i10);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m46115b() {
            C7212l.m30148t(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        /* JADX INFO: renamed from: c */
        public final int m46116c(int index) {
            return this.nextHeaderIndex + 1 + index;
        }

        /* JADX INFO: renamed from: d */
        public final int m46117d(int bytesToRecover) {
            int i10;
            int i11 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i10 = this.nextHeaderIndex;
                    if (length < i10 || bytesToRecover <= 0) {
                        break;
                    }
                    C11923d c11923d = this.dynamicTable[length];
                    Intrinsics.checkNotNull(c11923d);
                    int i12 = c11923d.hpackSize;
                    bytesToRecover -= i12;
                    this.dynamicTableByteCount -= i12;
                    this.headerCount--;
                    i11++;
                }
                C11923d[] c11923dArr = this.dynamicTable;
                System.arraycopy(c11923dArr, i10 + 1, c11923dArr, i10 + 1 + i11, this.headerCount);
                this.nextHeaderIndex += i11;
            }
            return i11;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final List<C11923d> m46118e() {
            List<C11923d> listM0 = CollectionsKt.m30014M0(this.headerList);
            this.headerList.clear();
            return listM0;
        }

        /* JADX INFO: renamed from: f */
        public final C4728h m46119f(int index) throws IOException {
            if (m46121h(index)) {
                return C11924e.f43682a.m46112c()[index].name;
            }
            int iM46116c = m46116c(index - C11924e.f43682a.m46112c().length);
            if (iM46116c >= 0) {
                C11923d[] c11923dArr = this.dynamicTable;
                if (iM46116c < c11923dArr.length) {
                    C11923d c11923d = c11923dArr[iM46116c];
                    Intrinsics.checkNotNull(c11923d);
                    return c11923d.name;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        /* JADX INFO: renamed from: g */
        public final void m46120g(int index, C11923d entry) {
            this.headerList.add(entry);
            int i10 = entry.hpackSize;
            if (index != -1) {
                C11923d c11923d = this.dynamicTable[m46116c(index)];
                Intrinsics.checkNotNull(c11923d);
                i10 -= c11923d.hpackSize;
            }
            int i11 = this.maxDynamicTableByteCount;
            if (i10 > i11) {
                m46115b();
                return;
            }
            int iM46117d = m46117d((this.dynamicTableByteCount + i10) - i11);
            if (index == -1) {
                int i12 = this.headerCount + 1;
                C11923d[] c11923dArr = this.dynamicTable;
                if (i12 > c11923dArr.length) {
                    C11923d[] c11923dArr2 = new C11923d[c11923dArr.length * 2];
                    System.arraycopy(c11923dArr, 0, c11923dArr2, c11923dArr.length, c11923dArr.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = c11923dArr2;
                }
                int i13 = this.nextHeaderIndex;
                this.nextHeaderIndex = i13 - 1;
                this.dynamicTable[i13] = entry;
                this.headerCount++;
            } else {
                this.dynamicTable[index + m46116c(index) + iM46117d] = entry;
            }
            this.dynamicTableByteCount += i10;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m46121h(int index) {
            return index >= 0 && index <= C11924e.f43682a.m46112c().length - 1;
        }

        /* JADX INFO: renamed from: i */
        public final int m46122i() {
            return C9056n.m36994b(this.source.readByte(), 255);
        }

        @NotNull
        /* JADX INFO: renamed from: j */
        public final C4728h m46123j() {
            int iM46122i = m46122i();
            boolean z10 = (iM46122i & Barcode.FORMAT_ITF) == 128;
            long jM46126m = m46126m(iM46122i, 127);
            if (!z10) {
                return this.source.mo22376M1(jM46126m);
            }
            C4722e c4722e = new C4722e();
            C11943x.f43840a.m46328b(this.source, jM46126m, c4722e);
            return c4722e.mo22371J2();
        }

        /* JADX INFO: renamed from: k */
        public final void m46124k() throws IOException {
            while (!this.source.mo22391c2()) {
                int iM36994b = C9056n.m36994b(this.source.readByte(), 255);
                if (iM36994b == 128) {
                    throw new IOException("index == 0");
                }
                if ((iM36994b & Barcode.FORMAT_ITF) == 128) {
                    m46125l(m46126m(iM36994b, 127) - 1);
                } else if (iM36994b == 64) {
                    m46128o();
                } else if ((iM36994b & 64) == 64) {
                    m46127n(m46126m(iM36994b, 63) - 1);
                } else if ((iM36994b & 32) == 32) {
                    int iM46126m = m46126m(iM36994b, 31);
                    this.maxDynamicTableByteCount = iM46126m;
                    if (iM46126m < 0 || iM46126m > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    m46114a();
                } else if (iM36994b == 16 || iM36994b == 0) {
                    m46130q();
                } else {
                    m46129p(m46126m(iM36994b, 15) - 1);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public final void m46125l(int index) throws IOException {
            if (m46121h(index)) {
                this.headerList.add(C11924e.f43682a.m46112c()[index]);
                return;
            }
            int iM46116c = m46116c(index - C11924e.f43682a.m46112c().length);
            if (iM46116c >= 0) {
                C11923d[] c11923dArr = this.dynamicTable;
                if (iM46116c < c11923dArr.length) {
                    List<C11923d> list = this.headerList;
                    C11923d c11923d = c11923dArr[iM46116c];
                    Intrinsics.checkNotNull(c11923d);
                    list.add(c11923d);
                    return;
                }
            }
            throw new IOException("Header index too large " + (index + 1));
        }

        /* JADX INFO: renamed from: m */
        public final int m46126m(int firstByte, int prefixMask) {
            int i10 = firstByte & prefixMask;
            if (i10 < prefixMask) {
                return i10;
            }
            int i11 = 0;
            while (true) {
                int iM46122i = m46122i();
                if ((iM46122i & Barcode.FORMAT_ITF) == 0) {
                    return prefixMask + (iM46122i << i11);
                }
                prefixMask += (iM46122i & 127) << i11;
                i11 += 7;
            }
        }

        /* JADX INFO: renamed from: n */
        public final void m46127n(int nameIndex) {
            m46120g(-1, new C11923d(m46119f(nameIndex), m46123j()));
        }

        /* JADX INFO: renamed from: o */
        public final void m46128o() {
            m46120g(-1, new C11923d(C11924e.f43682a.m46110a(m46123j()), m46123j()));
        }

        /* JADX INFO: renamed from: p */
        public final void m46129p(int index) throws IOException {
            this.headerList.add(new C11923d(m46119f(index), m46123j()));
        }

        /* JADX INFO: renamed from: q */
        public final void m46130q() throws IOException {
            this.headerList.add(new C11923d(C11924e.f43682a.m46110a(m46123j()), m46123j()));
        }

        public /* synthetic */ a(InterfaceC4737l0 interfaceC4737l0, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC4737l0, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    /* JADX INFO: renamed from: uv.e$b */
    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b#\u0010\u001cR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010&R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0016\u0010)\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010$R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0016\u0010-\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u0016\u0010/\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0016\u00101\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010$¨\u00062"}, m29992d2 = {"Luv/e$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "headerTableSizeSetting", BuildConfig.FLAVOR, "useCompression", "Lew/e;", "out", "<init>", "(IZLew/e;)V", BuildConfig.FLAVOR, "Luv/d;", "headerBlock", BuildConfig.FLAVOR, "g", "(Ljava/util/List;)V", "value", "prefixMask", "bits", "h", "(III)V", "Lew/h;", "data", "f", "(Lew/h;)V", "e", "(I)V", "b", "()V", "bytesToRecover", "c", "(I)I", "entry", "d", "(Luv/d;)V", "a", "I", "Z", "Lew/e;", "smallestHeaderTableSizeSetting", "emitDynamicTableSizeUpdate", "maxDynamicTableByteCount", BuildConfig.FLAVOR, "[Luv/d;", "dynamicTable", "nextHeaderIndex", "i", "headerCount", "j", "dynamicTableByteCount", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int headerTableSizeSetting;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean useCompression;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final C4722e out;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int smallestHeaderTableSizeSetting;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean emitDynamicTableSizeUpdate;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public int maxDynamicTableByteCount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @NotNull
        public C11923d[] dynamicTable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public int nextHeaderIndex;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int headerCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int dynamicTableByteCount;

        public b(int i10, boolean z10, @NotNull C4722e out) {
            Intrinsics.checkNotNullParameter(out, "out");
            this.headerTableSizeSetting = i10;
            this.useCompression = z10;
            this.out = out;
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.maxDynamicTableByteCount = i10;
            C11923d[] c11923dArr = new C11923d[8];
            this.dynamicTable = c11923dArr;
            this.nextHeaderIndex = c11923dArr.length - 1;
        }

        /* JADX INFO: renamed from: a */
        public final void m46131a() {
            int i10 = this.maxDynamicTableByteCount;
            int i11 = this.dynamicTableByteCount;
            if (i10 < i11) {
                if (i10 == 0) {
                    m46132b();
                } else {
                    m46133c(i11 - i10);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m46132b() {
            C7212l.m30148t(this.dynamicTable, null, 0, 0, 6, null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        /* JADX INFO: renamed from: c */
        public final int m46133c(int bytesToRecover) {
            int i10;
            int i11 = 0;
            if (bytesToRecover > 0) {
                int length = this.dynamicTable.length;
                while (true) {
                    length--;
                    i10 = this.nextHeaderIndex;
                    if (length < i10 || bytesToRecover <= 0) {
                        break;
                    }
                    C11923d c11923d = this.dynamicTable[length];
                    Intrinsics.checkNotNull(c11923d);
                    bytesToRecover -= c11923d.hpackSize;
                    int i12 = this.dynamicTableByteCount;
                    C11923d c11923d2 = this.dynamicTable[length];
                    Intrinsics.checkNotNull(c11923d2);
                    this.dynamicTableByteCount = i12 - c11923d2.hpackSize;
                    this.headerCount--;
                    i11++;
                }
                C11923d[] c11923dArr = this.dynamicTable;
                System.arraycopy(c11923dArr, i10 + 1, c11923dArr, i10 + 1 + i11, this.headerCount);
                C11923d[] c11923dArr2 = this.dynamicTable;
                int i13 = this.nextHeaderIndex;
                Arrays.fill(c11923dArr2, i13 + 1, i13 + 1 + i11, (Object) null);
                this.nextHeaderIndex += i11;
            }
            return i11;
        }

        /* JADX INFO: renamed from: d */
        public final void m46134d(C11923d entry) {
            int i10 = entry.hpackSize;
            int i11 = this.maxDynamicTableByteCount;
            if (i10 > i11) {
                m46132b();
                return;
            }
            m46133c((this.dynamicTableByteCount + i10) - i11);
            int i12 = this.headerCount + 1;
            C11923d[] c11923dArr = this.dynamicTable;
            if (i12 > c11923dArr.length) {
                C11923d[] c11923dArr2 = new C11923d[c11923dArr.length * 2];
                System.arraycopy(c11923dArr, 0, c11923dArr2, c11923dArr.length, c11923dArr.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = c11923dArr2;
            }
            int i13 = this.nextHeaderIndex;
            this.nextHeaderIndex = i13 - 1;
            this.dynamicTable[i13] = entry;
            this.headerCount++;
            this.dynamicTableByteCount += i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m46135e(int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            int iMin = Math.min(headerTableSizeSetting, 16384);
            int i10 = this.maxDynamicTableByteCount;
            if (i10 == iMin) {
                return;
            }
            if (iMin < i10) {
                this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, iMin);
            }
            this.emitDynamicTableSizeUpdate = true;
            this.maxDynamicTableByteCount = iMin;
            m46131a();
        }

        /* JADX INFO: renamed from: f */
        public final void m46136f(@NotNull C4728h data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.useCompression) {
                C11943x c11943x = C11943x.f43840a;
                if (c11943x.m46330d(data) < data.m22450I()) {
                    C4722e c4722e = new C4722e();
                    c11943x.m46329c(data, c4722e);
                    C4728h c4728hMo22371J2 = c4722e.mo22371J2();
                    m46138h(c4728hMo22371J2.m22450I(), 127, Barcode.FORMAT_ITF);
                    this.out.mo22425z1(c4728hMo22371J2);
                    return;
                }
            }
            m46138h(data.m22450I(), 127, 0);
            this.out.mo22425z1(data);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        /* JADX INFO: renamed from: g */
        public final void m46137g(@NotNull List<C11923d> headerBlock) {
            int length;
            int length2;
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            if (this.emitDynamicTableSizeUpdate) {
                int i10 = this.smallestHeaderTableSizeSetting;
                if (i10 < this.maxDynamicTableByteCount) {
                    m46138h(i10, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                m46138h(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = headerBlock.size();
            for (int i11 = 0; i11 < size; i11++) {
                C11923d c11923d = headerBlock.get(i11);
                C4728h c4728hMo22454N = c11923d.name.mo22454N();
                C4728h c4728h = c11923d.value;
                C11924e c11924e = C11924e.f43682a;
                Integer num = c11924e.m46111b().get(c4728hMo22454N);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (Intrinsics.m30301c(c11924e.m46112c()[iIntValue].value, c4728h)) {
                        length = length2;
                    } else if (Intrinsics.m30301c(c11924e.m46112c()[length2].value, c4728h)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.dynamicTable.length;
                    for (int i12 = this.nextHeaderIndex + 1; i12 < length3; i12++) {
                        C11923d c11923d2 = this.dynamicTable[i12];
                        Intrinsics.checkNotNull(c11923d2);
                        if (Intrinsics.m30301c(c11923d2.name, c4728hMo22454N)) {
                            C11923d c11923d3 = this.dynamicTable[i12];
                            Intrinsics.checkNotNull(c11923d3);
                            if (Intrinsics.m30301c(c11923d3.value, c4728h)) {
                                length2 = C11924e.f43682a.m46112c().length + (i12 - this.nextHeaderIndex);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.nextHeaderIndex) + C11924e.f43682a.m46112c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    m46138h(length2, 127, Barcode.FORMAT_ITF);
                } else if (length == -1) {
                    this.out.writeByte(64);
                    m46136f(c4728hMo22454N);
                    m46136f(c4728h);
                    m46134d(c11923d);
                } else if (!c4728hMo22454N.m22451J(C11923d.f43673e) || Intrinsics.m30301c(C11923d.f43678j, c4728hMo22454N)) {
                    m46138h(length, 63, 64);
                    m46136f(c4728h);
                    m46134d(c11923d);
                } else {
                    m46138h(length, 15, 0);
                    m46136f(c4728h);
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m46138h(int value, int prefixMask, int bits) {
            if (value < prefixMask) {
                this.out.writeByte(value | bits);
                return;
            }
            this.out.writeByte(bits | prefixMask);
            int i10 = value - prefixMask;
            while (i10 >= 128) {
                this.out.writeByte(128 | (i10 & 127));
                i10 >>>= 7;
            }
            this.out.writeByte(i10);
        }

        public /* synthetic */ b(int i10, boolean z10, C4722e c4722e, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? Barcode.FORMAT_AZTEC : i10, (i11 & 2) != 0 ? true : z10, c4722e);
        }
    }
}
