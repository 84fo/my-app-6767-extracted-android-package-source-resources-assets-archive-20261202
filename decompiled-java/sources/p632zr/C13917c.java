package p632zr;

import android.app.Application;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import cu.C3457a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import lu.C7712b;
import lu.C7713c;
import mv.AbstractC8403i0;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0950a2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p467u2.C11580c;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7229u;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zr.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 52\u00020\u0001:\u0004\u001b\u0016\u0010%B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ+\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\f0\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ \u0010!\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001dH\u0082@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&RT\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00110'0'2\u001e\u0010)\u001a\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00110'0'8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b%\u0010+R\"\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010-0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, m29992d2 = {"Lzr/c;", "Lzr/a;", "Lmv/d0;", "okHttpClient", "Landroid/app/Application;", "context", "Lav/p0;", "coroutineScope", "<init>", "(Lmv/d0;Landroid/app/Application;Lav/p0;)V", "Landroid/os/Bundle;", "outState", BuildConfig.FLAVOR, "e", "(Landroid/os/Bundle;)V", "inState", "b", BuildConfig.FLAVOR, "fontUrl", "Lkotlin/Function1;", "Landroid/graphics/Typeface;", "onSuccess", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "Lzr/g;", "remoteFonts", "c", "(Ljava/util/List;)V", "Ljava/io/File;", "m", "()Ljava/io/File;", "destinationFile", "k", "(Ljava/lang/String;Ljava/io/File;Leu/b;)Ljava/lang/Object;", "Lmv/d0;", "Landroid/app/Application;", "d", "Lav/p0;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;", "value", "Ljava/util/Map;", "()Ljava/util/Map;", "fontDownloaderMapping", "Lzr/c$d;", "f", "fontCache", BuildConfig.FLAVOR, "Lzr/c$b;", "g", "Ljava/util/List;", "onFontDownloadedCallbacks", "h", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13917c implements InterfaceC13915a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C8393d0 okHttpClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Application context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Map<String, Map<StyleElements.FontWeight, String>> fontDownloaderMapping;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, d> fontCache;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<b> onFontDownloadedCallbacks;

    /* JADX INFO: renamed from: zr.c$b */
    @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lzr/c$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "url", "Lkotlin/Function1;", "Landroid/graphics/Typeface;", BuildConfig.FLAVOR, "onFontDownloaded", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function1<Typeface, Unit> onFontDownloaded;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull String url, @NotNull Function1<? super Typeface, Unit> onFontDownloaded) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(onFontDownloaded, "onFontDownloaded");
            this.url = url;
            this.onFontDownloaded = onFontDownloaded;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Function1<Typeface, Unit> m52637a() {
            return this.onFontDownloaded;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: renamed from: zr.c$c */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R/\u0010\u0005\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00030\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lzr/c$c;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;", "fontDownloaderMapping", "<init>", "(Ljava/util/Map;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Map<StyleElements.FontWeight, String>> fontDownloaderMapping;

        /* JADX INFO: renamed from: zr.c$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    String string = parcel.readString();
                    int i12 = parcel.readInt();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(i12);
                    for (int i13 = 0; i13 != i12; i13++) {
                        linkedHashMap2.put(StyleElements.FontWeight.valueOf(parcel.readString()), parcel.readString());
                    }
                    linkedHashMap.put(string, linkedHashMap2);
                }
                return new c(linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull Map<String, Map<StyleElements.FontWeight, String>> fontDownloaderMapping) {
            Intrinsics.checkNotNullParameter(fontDownloaderMapping, "fontDownloaderMapping");
            this.fontDownloaderMapping = fontDownloaderMapping;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Map<String, Map<StyleElements.FontWeight, String>> m52639a() {
            return this.fontDownloaderMapping;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Map<String, Map<StyleElements.FontWeight, String>> map = this.fontDownloaderMapping;
            dest.writeInt(map.size());
            for (Map.Entry<String, Map<StyleElements.FontWeight, String>> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                Map<StyleElements.FontWeight, String> value = entry.getValue();
                dest.writeInt(value.size());
                for (Map.Entry<StyleElements.FontWeight, String> entry2 : value.entrySet()) {
                    dest.writeString(entry2.getKey().name());
                    dest.writeString(entry2.getValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: zr.c$d */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m29992d2 = {"Lzr/c$d;", BuildConfig.FLAVOR, "b", "a", "Lzr/c$d$a;", "Lzr/c$d$b;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d {

        /* JADX INFO: renamed from: zr.c$d$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lzr/c$d$a;", "Lzr/c$d;", "Landroid/graphics/Typeface;", "typeface", "<init>", "(Landroid/graphics/Typeface;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Cached implements d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Typeface typeface;

            public Cached(@NotNull Typeface typeface) {
                Intrinsics.checkNotNullParameter(typeface, "typeface");
                this.typeface = typeface;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Typeface getTypeface() {
                return this.typeface;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Cached) && Intrinsics.m30301c(this.typeface, ((Cached) other).typeface);
            }

            public int hashCode() {
                return this.typeface.hashCode();
            }

            @NotNull
            public String toString() {
                return "Cached(typeface=" + this.typeface + ")";
            }
        }

        /* JADX INFO: renamed from: zr.c$d$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Lzr/c$d$b;", "Lzr/c$d;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b implements d {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f50518a = new b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1662305117;
            }

            @NotNull
            public String toString() {
                return "Downloading";
            }
        }
    }

    /* JADX INFO: renamed from: zr.c$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.styling.remoteFonts.RealFontDownloader$downloadFont$1", m26366f = "RealFontDownloader.kt", m26367l = {84, 90}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f50519t;

        /* JADX INFO: renamed from: u */
        public Object f50520u;

        /* JADX INFO: renamed from: v */
        public int f50521v;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f50523x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Function1<Typeface, Unit> f50524y;

        /* JADX INFO: renamed from: zr.c$e$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.styling.remoteFonts.RealFontDownloader$downloadFont$1$1", m26366f = "RealFontDownloader.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f50525t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Function1<Typeface, Unit> f50526u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Typeface f50527v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ C13917c f50528w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ String f50529x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Typeface, Unit> function1, Typeface typeface, C13917c c13917c, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f50526u = function1;
                this.f50527v = typeface;
                this.f50528w = c13917c;
                this.f50529x = str;
            }

            /* JADX INFO: renamed from: p */
            public static final boolean m52646p(String str, b bVar) {
                return Intrinsics.m30301c(bVar.getUrl(), str);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f50526u, this.f50527v, this.f50528w, this.f50529x, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f50525t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                Function1<Typeface, Unit> function1 = this.f50526u;
                Typeface typeface = this.f50527v;
                Intrinsics.checkNotNull(typeface);
                function1.invoke(typeface);
                List list = this.f50528w.onFontDownloadedCallbacks;
                String str = this.f50529x;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (Intrinsics.m30301c(((b) obj2).getUrl(), str)) {
                        arrayList.add(obj2);
                    }
                }
                List list2 = this.f50528w.onFontDownloadedCallbacks;
                final String str2 = this.f50529x;
                C7229u.m30248F(list2, new Function1() { // from class: zr.e
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(C13917c.e.a.m52646p(str2, (C13917c.b) obj3));
                    }
                });
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = arrayList.get(i10);
                    i10++;
                    Function1<Typeface, Unit> function1M52637a = ((b) obj3).m52637a();
                    Typeface typeface2 = this.f50527v;
                    Intrinsics.checkNotNull(typeface2);
                    function1M52637a.invoke(typeface2);
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, Function1<? super Typeface, Unit> function1, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f50523x = str;
            this.f50524y = function1;
        }

        /* JADX INFO: renamed from: p */
        public static final boolean m52644p(String str, b bVar) {
            return Intrinsics.m30301c(bVar.getUrl(), str);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C13917c.this.new e(this.f50523x, this.f50524y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            if (p019av.C0987i.m5707g(r10, r3, r9) == r0) goto L20;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            File fileM52636m;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f50521v;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    fileM52636m = C13917c.this.m52636m();
                    C13917c c13917c = C13917c.this;
                    String str = this.f50523x;
                    this.f50519t = fileM52636m;
                    this.f50521v = 1;
                    if (c13917c.m52635k(str, fileM52636m, this) == objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    fileM52636m = (File) this.f50519t;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
                Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM52636m);
                Map map = C13917c.this.fontCache;
                String str2 = this.f50523x;
                Intrinsics.checkNotNull(typefaceCreateFromFile);
                map.put(str2, new d.Cached(typefaceCreateFromFile));
                fileM52636m.delete();
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar = new a(this.f50524y, typefaceCreateFromFile, C13917c.this, this.f50523x, null);
                this.f50519t = C6015l.m26378a(fileM52636m);
                this.f50520u = C6015l.m26378a(typefaceCreateFromFile);
                this.f50521v = 2;
            } catch (Exception unused) {
                C13917c.this.fontCache.put(this.f50523x, null);
                List list = C13917c.this.onFontDownloadedCallbacks;
                final String str3 = this.f50523x;
                C7229u.m30248F(list, new Function1() { // from class: zr.d
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C13917c.e.m52644p(str3, (C13917c.b) obj2));
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: zr.c$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.styling.remoteFonts.RealFontDownloader", m26366f = "RealFontDownloader.kt", m26367l = {138}, m26368m = "downloadFontFile")
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f50530t;

        /* JADX INFO: renamed from: u */
        public Object f50531u;

        /* JADX INFO: renamed from: v */
        public Object f50532v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f50533w;

        /* JADX INFO: renamed from: y */
        public int f50535y;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f50533w = obj;
            this.f50535y |= Integer.MIN_VALUE;
            return C13917c.this.m52635k(null, null, this);
        }
    }

    /* JADX INFO: renamed from: zr.c$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(Boolean.valueOf(((C13921g) t10).m52653d()), Boolean.valueOf(((C13921g) t8).m52653d()));
        }
    }

    public C13917c(@NotNull C8393d0 okHttpClient, @NotNull Application context, @NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.okHttpClient = okHttpClient;
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.fontDownloaderMapping = new LinkedHashMap();
        this.fontCache = new LinkedHashMap();
        this.onFontDownloadedCallbacks = new ArrayList();
    }

    /* JADX INFO: renamed from: l */
    public static final C8401h0 m52634l(C13917c c13917c, C8397f0 c8397f0) {
        return c13917c.okHttpClient.mo34289a(c8397f0).mo34365j();
    }

    @Override // p632zr.InterfaceC13915a
    /* JADX INFO: renamed from: a */
    public void mo52622a(@NotNull String fontUrl, @NotNull Function1<? super Typeface, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(fontUrl, "fontUrl");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        d dVar = this.fontCache.get(fontUrl);
        if (dVar instanceof d.Cached) {
            onSuccess.invoke(((d.Cached) dVar).getTypeface());
            return;
        }
        d.b bVar = d.b.f50518a;
        if (Intrinsics.m30301c(dVar, bVar)) {
            this.onFontDownloadedCallbacks.add(new b(fontUrl, onSuccess));
        } else {
            if (dVar != null) {
                throw new C13944l();
            }
            this.fontCache.put(fontUrl, bVar);
            C0997k.m5804d(this.coroutineScope, null, null, new e(fontUrl, onSuccess, null), 3, null);
        }
    }

    @Override // p632zr.InterfaceC13915a
    /* JADX INFO: renamed from: b */
    public void mo52623b(@Nullable Bundle inState) {
        Map<String, Map<StyleElements.FontWeight, String>> linkedHashMap;
        c cVar;
        if (inState == null || (cVar = (c) C11580c.m44976a(inState, "font_downloader_mapping", c.class)) == null || (linkedHashMap = cVar.m52639a()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.fontDownloaderMapping = linkedHashMap;
    }

    @Override // p632zr.InterfaceC13915a
    /* JADX INFO: renamed from: c */
    public void mo52624c(@Nullable List<C13921g> remoteFonts) {
        if (remoteFonts == null) {
            remoteFonts = C7220p.m30215k();
        }
        for (C13921g c13921g : CollectionsKt.m30007F0(remoteFonts, new g())) {
            String fontFamilyName = c13921g.getFontFamilyName();
            String url = c13921g.getUrl();
            StyleElements.FontWeight fontWeight = c13921g.getFontWeight();
            if (fontFamilyName != null && url != null && fontWeight != null) {
                Map<String, Map<StyleElements.FontWeight, String>> mapMo52625d = mo52625d();
                Map<StyleElements.FontWeight, String> linkedHashMap = mapMo52625d.get(fontFamilyName);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    mapMo52625d.put(fontFamilyName, linkedHashMap);
                }
                linkedHashMap.put(fontWeight, url);
            }
        }
    }

    @Override // p632zr.InterfaceC13915a
    @NotNull
    /* JADX INFO: renamed from: d */
    public Map<String, Map<StyleElements.FontWeight, String>> mo52625d() {
        return this.fontDownloaderMapping;
    }

    @Override // p632zr.InterfaceC13915a
    /* JADX INFO: renamed from: e */
    public void mo52626e(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putParcelable("font_downloader_mapping", new c(mo52625d()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m52635k(String str, File file, InterfaceC4681b<? super Unit> interfaceC4681b) {
        f fVar;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i10 = fVar.f50535y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f50535y = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        Object objM5580b = fVar.f50533w;
        Object objM24843e = C5447c.m24843e();
        int i11 = fVar.f50535y;
        if (i11 == 0) {
            C13947o.m52701b(objM5580b);
            final C8397f0 c8397f0M34384b = new C8397f0.a().m34402t(str).m34384b();
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            Function0 function0 = new Function0() { // from class: zr.b
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C13917c.m52634l(this.f50505a, c8397f0M34384b);
                }
            };
            fVar.f50530t = C6015l.m26378a(str);
            fVar.f50531u = file;
            fVar.f50532v = C6015l.m26378a(c8397f0M34384b);
            fVar.f50535y = 1;
            objM5580b = C0950a2.m5580b(abstractC1003l0M5662b, function0, fVar);
            if (objM5580b == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file = (File) fVar.f50531u;
            C13947o.m52701b(objM5580b);
        }
        C8401h0 c8401h0 = (C8401h0) objM5580b;
        try {
            AbstractC8403i0 body = c8401h0.getBody();
            InputStream inputStreamM34480a = body != null ? body.m34480a() : null;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                if (inputStreamM34480a != null) {
                    try {
                        C6005b.m26364d(C7712b.m31847b(inputStreamM34480a, fileOutputStream, 0, 2, null));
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
                C7713c.m31849a(inputStreamM34480a, null);
                C7713c.m31849a(c8401h0, null);
                return Unit.f28062a;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C7713c.m31849a(inputStreamM34480a, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                C7713c.m31849a(c8401h0, th6);
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final File m52636m() {
        File file = new File(new File(this.context.getCacheDir(), ".com.withpersona.sdk2.inquiry"), "fonts");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, UUID.randomUUID().toString());
    }
}
