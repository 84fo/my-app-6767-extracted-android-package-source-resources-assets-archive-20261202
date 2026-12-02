package com.roblox.client.widgets;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import bh.C1285l0;
import bh.C1291n0;
import bh.C1294o0;
import bh.C1303r0;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.roblox.client.shortcuts.PinShortcutHandler;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import hu.C6362b;
import hu.InterfaceC6361a;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p069d7.C3584b;
import p140fu.C5447c;
import p265l6.C7447d0;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p340ok.C9721q;
import p471u6.C11657g;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.EnumC13144c;
import p584y6.ErrorResult;
import p584y6.ImageRequest;
import p584y6.InterfaceC13152k;
import p584y6.SuccessResult;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import tk.C11394c;

/* JADX INFO: renamed from: com.roblox.client.widgets.a */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u000245B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J8\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\nH\u0082@¢\u0006\u0004\b\"\u0010#J0\u0010&\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b&\u0010'J)\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,J'\u0010.\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010/J,\u00102\u001a\u000600j\u0002`12\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\bH\u0082@¢\u0006\u0004\b2\u00103¨\u00066"}, m29992d2 = {"Lcom/roblox/client/widgets/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "options", BuildConfig.FLAVOR, "variant", "Lcom/roblox/client/widgets/a$b;", "i", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)Lcom/roblox/client/widgets/a$b;", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", BuildConfig.FLAVOR, "appWidgetId", "config", BuildConfig.FLAVOR, "o", "(Landroid/appwidget/AppWidgetManager;Landroid/content/Context;ILcom/roblox/client/widgets/a$b;Leu/b;)Ljava/lang/Object;", PinShortcutHandler.EXTRA_PLACE_ID, "thumbnailUrl", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "recentlyPlayedData", "m", "(Ljava/lang/String;Landroid/content/Context;Lcom/roblox/client/widgets/a$b;Landroid/appwidget/AppWidgetManager;ILeu/b;)Ljava/lang/Object;", "k", "(Landroid/content/Context;Lcom/roblox/client/widgets/a$b;Landroid/appwidget/AppWidgetManager;I)V", "Lorg/json/JSONObject;", "experience", "Landroid/widget/RemoteViews;", "remoteViews", "n", "(Lorg/json/JSONObject;Landroid/content/Context;Landroid/widget/RemoteViews;Lcom/roblox/client/widgets/a$b;Leu/b;)Ljava/lang/Object;", "Lorg/json/JSONArray;", "jsonArray", "l", "(Landroid/content/Context;Landroid/widget/RemoteViews;Lcom/roblox/client/widgets/a$b;Lorg/json/JSONArray;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "sizeName", "Landroid/app/PendingIntent;", "h", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/String;)Landroid/app/PendingIntent;", "entryPoint", "g", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Landroid/graphics/Bitmap;", "Lcoil3/Bitmap;", "f", "(Landroid/content/Context;JLjava/lang/String;Leu/b;)Ljava/lang/Object;", "b", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3070a {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C3070a f12436a = new C3070a();

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12437a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.LARGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12437a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u001aR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#\"\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)¨\u0006*"}, m29992d2 = {"Lcom/roblox/client/widgets/a$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "layoutId", "itemLayoutId", "emptyLayoutId", "totalItems", BuildConfig.FLAVOR, "showRating", BuildConfig.FLAVOR, "typeName", "Lcom/roblox/client/widgets/a$c;", "size", "<init>", "(IIIIZLjava/lang/String;Lcom/roblox/client/widgets/a$c;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", "setLayoutId", "(I)V", "b", "setItemLayoutId", "setEmptyLayoutId", "d", "f", "setTotalItems", "e", "Z", "()Z", "setShowRating", "(Z)V", "Ljava/lang/String;", "g", "Lcom/roblox/client/widgets/a$c;", "()Lcom/roblox/client/widgets/a$c;", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class WidgetLayoutConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public int layoutId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int itemLayoutId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public int emptyLayoutId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public int totalItems;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public boolean showRating;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String typeName;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final c size;

        public WidgetLayoutConfig(int i10, int i11, int i12, int i13, boolean z10, @NotNull String typeName, @NotNull c size) {
            Intrinsics.checkNotNullParameter(typeName, "typeName");
            Intrinsics.checkNotNullParameter(size, "size");
            this.layoutId = i10;
            this.itemLayoutId = i11;
            this.emptyLayoutId = i12;
            this.totalItems = i13;
            this.showRating = z10;
            this.typeName = typeName;
            this.size = size;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEmptyLayoutId() {
            return this.emptyLayoutId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getItemLayoutId() {
            return this.itemLayoutId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getLayoutId() {
            return this.layoutId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getShowRating() {
            return this.showRating;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final c getSize() {
            return this.size;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WidgetLayoutConfig)) {
                return false;
            }
            WidgetLayoutConfig widgetLayoutConfig = (WidgetLayoutConfig) other;
            return this.layoutId == widgetLayoutConfig.layoutId && this.itemLayoutId == widgetLayoutConfig.itemLayoutId && this.emptyLayoutId == widgetLayoutConfig.emptyLayoutId && this.totalItems == widgetLayoutConfig.totalItems && this.showRating == widgetLayoutConfig.showRating && Intrinsics.m30301c(this.typeName, widgetLayoutConfig.typeName) && this.size == widgetLayoutConfig.size;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getTotalItems() {
            return this.totalItems;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTypeName() {
            return this.typeName;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.layoutId) * 31) + Integer.hashCode(this.itemLayoutId)) * 31) + Integer.hashCode(this.emptyLayoutId)) * 31) + Integer.hashCode(this.totalItems)) * 31) + Boolean.hashCode(this.showRating)) * 31) + this.typeName.hashCode()) * 31) + this.size.hashCode();
        }

        @NotNull
        public String toString() {
            return "WidgetLayoutConfig(layoutId=" + this.layoutId + ", itemLayoutId=" + this.itemLayoutId + ", emptyLayoutId=" + this.emptyLayoutId + ", totalItems=" + this.totalItems + ", showRating=" + this.showRating + ", typeName=" + this.typeName + ", size=" + this.size + ")";
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m29992d2 = {"Lcom/roblox/client/widgets/a$c;", BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public enum c {
        SMALL,
        MEDIUM,
        LARGE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC6361a f12449e = C6362b.m27375a(m16171a());
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdater", m26366f = "RecentlyPlayedWidgetUpdater.kt", m26367l = {431}, m26368m = "fetchThumbnail", m26369v = 1)
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f12450A;

        /* JADX INFO: renamed from: C */
        public int f12452C;

        /* JADX INFO: renamed from: t */
        public Object f12453t;

        /* JADX INFO: renamed from: u */
        public Object f12454u;

        /* JADX INFO: renamed from: v */
        public Object f12455v;

        /* JADX INFO: renamed from: w */
        public Object f12456w;

        /* JADX INFO: renamed from: x */
        public Object f12457x;

        /* JADX INFO: renamed from: y */
        public Object f12458y;

        /* JADX INFO: renamed from: z */
        public long f12459z;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12450A = obj;
            this.f12452C |= Integer.MIN_VALUE;
            return C3070a.this.m16154f(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", "Landroid/widget/RemoteViews;", "<anonymous>", "(Lav/p0;)Landroid/widget/RemoteViews;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdater$renderMedLargeLayout$2", m26366f = "RecentlyPlayedWidgetUpdater.kt", m26367l = {290}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super RemoteViews>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ RemoteViews f12460A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ JSONArray f12461B;

        /* JADX INFO: renamed from: C */
        public final /* synthetic */ WidgetLayoutConfig f12462C;

        /* JADX INFO: renamed from: D */
        public final /* synthetic */ Context f12463D;

        /* JADX INFO: renamed from: t */
        public int f12464t;

        /* JADX INFO: renamed from: u */
        public int f12465u;

        /* JADX INFO: renamed from: v */
        public Object f12466v;

        /* JADX INFO: renamed from: w */
        public Object f12467w;

        /* JADX INFO: renamed from: x */
        public Object f12468x;

        /* JADX INFO: renamed from: y */
        public long f12469y;

        /* JADX INFO: renamed from: z */
        public int f12470z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(RemoteViews remoteViews, JSONArray jSONArray, WidgetLayoutConfig widgetLayoutConfig, Context context, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12460A = remoteViews;
            this.f12461B = jSONArray;
            this.f12462C = widgetLayoutConfig;
            this.f12463D = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f12460A, this.f12461B, this.f12462C, this.f12463D, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super RemoteViews> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0048  */
        /* JADX WARN: Code duplicated, block: B:12:0x0080 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:13:0x0081  */
        /* JADX WARN: Code duplicated, block: B:16:0x00c3  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0081 -> B:14:0x0082). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 266
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.roblox.client.widgets.C3070a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdater", m26366f = "RecentlyPlayedWidgetUpdater.kt", m26367l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 209}, m26368m = "renderRecentlyPlayed", m26369v = 1)
    public static final class f extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f12471A;

        /* JADX INFO: renamed from: C */
        public int f12473C;

        /* JADX INFO: renamed from: t */
        public Object f12474t;

        /* JADX INFO: renamed from: u */
        public Object f12475u;

        /* JADX INFO: renamed from: v */
        public Object f12476v;

        /* JADX INFO: renamed from: w */
        public Object f12477w;

        /* JADX INFO: renamed from: x */
        public Object f12478x;

        /* JADX INFO: renamed from: y */
        public Object f12479y;

        /* JADX INFO: renamed from: z */
        public int f12480z;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12471A = obj;
            this.f12473C |= Integer.MIN_VALUE;
            return C3070a.this.m16161m(null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdater", m26366f = "RecentlyPlayedWidgetUpdater.kt", m26367l = {251}, m26368m = "renderSmallLayout", m26369v = 1)
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public /* synthetic */ Object f12481A;

        /* JADX INFO: renamed from: C */
        public int f12483C;

        /* JADX INFO: renamed from: t */
        public Object f12484t;

        /* JADX INFO: renamed from: u */
        public Object f12485u;

        /* JADX INFO: renamed from: v */
        public Object f12486v;

        /* JADX INFO: renamed from: w */
        public Object f12487w;

        /* JADX INFO: renamed from: x */
        public Object f12488x;

        /* JADX INFO: renamed from: y */
        public Object f12489y;

        /* JADX INFO: renamed from: z */
        public long f12490z;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12481A = obj;
            this.f12483C |= Integer.MIN_VALUE;
            return C3070a.this.m16162n(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.roblox.client.widgets.a$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.roblox.client.widgets.RecentlyPlayedWidgetUpdater", m26366f = "RecentlyPlayedWidgetUpdater.kt", m26367l = {147, 165}, m26368m = "updateRecentlyPlayedWidget", m26369v = 1)
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: B */
        public int f12492B;

        /* JADX INFO: renamed from: t */
        public Object f12493t;

        /* JADX INFO: renamed from: u */
        public Object f12494u;

        /* JADX INFO: renamed from: v */
        public Object f12495v;

        /* JADX INFO: renamed from: w */
        public Object f12496w;

        /* JADX INFO: renamed from: x */
        public int f12497x;

        /* JADX INFO: renamed from: y */
        public int f12498y;

        /* JADX INFO: renamed from: z */
        public /* synthetic */ Object f12499z;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f12499z = obj;
            this.f12492B |= Integer.MIN_VALUE;
            return C3070a.this.m16163o(null, null, 0, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m16154f(Context context, long j10, String str, InterfaceC4681b<? super Bitmap> interfaceC4681b) throws Throwable {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i10 = dVar.f12452C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f12452C = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object objMo31122a = dVar.f12450A;
        Object objM24843e = C5447c.m24843e();
        int i11 = dVar.f12452C;
        if (i11 == 0) {
            C13947o.m52701b(objMo31122a);
            InterfaceC7468s interfaceC7468sM31035a = C7447d0.m31035a(context);
            RecentlyPlayedWidgetHandler recentlyPlayedWidgetHandler = RecentlyPlayedWidgetHandler.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String cachedWidgetVariant = recentlyPlayedWidgetHandler.getCachedWidgetVariant(applicationContext);
            String strM16158j = m16158j(String.valueOf(j10), str, cachedWidgetVariant);
            ImageRequest.a aVarM50274j = new ImageRequest.a(context).m50267c(str).m50270f(strM16158j).m50274j(strM16158j);
            EnumC13144c enumC13144c = EnumC13144c.READ_ONLY;
            ImageRequest imageRequestM50266b = C13150i.m50324j(C13151j.m50326a(C13151j.m50327b(aVarM50274j.m50276l(enumC13144c).m50271g(enumC13144c).m50277m(EnumC13144c.DISABLED), Bitmap.Config.RGB_565), false), new C3584b(16.0f)).m50266b();
            dVar.f12453t = C6015l.m26378a(context);
            dVar.f12454u = C6015l.m26378a(str);
            dVar.f12455v = C6015l.m26378a(interfaceC7468sM31035a);
            dVar.f12456w = C6015l.m26378a(cachedWidgetVariant);
            dVar.f12457x = C6015l.m26378a(strM16158j);
            dVar.f12458y = C6015l.m26378a(imageRequestM50266b);
            dVar.f12459z = j10;
            dVar.f12452C = 1;
            objMo31122a = interfaceC7468sM31035a.mo31122a(imageRequestM50266b, dVar);
            if (objMo31122a == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objMo31122a);
        }
        InterfaceC13152k interfaceC13152k = (InterfaceC13152k) objMo31122a;
        if (interfaceC13152k instanceof ErrorResult) {
            throw ((ErrorResult) interfaceC13152k).getThrowable();
        }
        Intrinsics.m30302d(interfaceC13152k, "null cannot be cast to non-null type coil3.request.SuccessResult");
        return C7471v.m31149g(((SuccessResult) interfaceC13152k).getImage(), 0, 0, 3, null);
    }

    /* JADX INFO: renamed from: g */
    public final PendingIntent m16155g(Context context, String entryPoint, String sizeName) {
        Intent intent = new Intent("android.intent.action.VIEW", new Uri.Builder().scheme("roblox").authority("open").appendPath("widget").appendQueryParameter("entry_point", entryPoint).appendQueryParameter("joinAttemptOrigin", "RecentsWidget" + sizeName).build());
        intent.setPackage(context.getPackageName());
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(context, entryPoint.hashCode(), intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    /* JADX INFO: renamed from: h */
    public final PendingIntent m16156h(Context context, Long placeId, String sizeName) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("roblox").authority("experiences").appendPath("start").appendQueryParameter("joinAttemptOrigin", "RecentsWidget" + sizeName);
        if (placeId != null) {
            builderAppendQueryParameter.appendQueryParameter(PinShortcutHandler.EXTRA_PLACE_ID, String.valueOf(placeId.longValue()));
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage(context.getPackageName());
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(context, placeId != null ? (int) placeId.longValue() : 0, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final WidgetLayoutConfig m16157i(@NotNull Context context, @NotNull Bundle options, @NotNull String variant) {
        WidgetLayoutConfig widgetLayoutConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(variant, "variant");
        float f10 = options.getInt("appWidgetMinWidth") * context.getResources().getDisplayMetrics().density;
        float f11 = options.getInt("appWidgetMinHeight") * context.getResources().getDisplayMetrics().density;
        float dimension = context.getResources().getDimension(C1285l0.f5204e);
        float dimension2 = context.getResources().getDimension(C1285l0.f5203d);
        RecentlyPlayedWidgetHandler.EnumC3058a enumC3058a = RecentlyPlayedWidgetHandler.EnumC3058a.V2;
        if (Intrinsics.m30301c(variant, enumC3058a.getValue())) {
            int i10 = C1294o0.f5324D;
            widgetLayoutConfig = new WidgetLayoutConfig(i10, i10, C1294o0.f5346t, 1, true, "Small_V2", c.SMALL);
        } else {
            int i11 = C1294o0.f5323C;
            widgetLayoutConfig = new WidgetLayoutConfig(i11, i11, C1294o0.f5346t, 1, true, "Small_V1", c.SMALL);
        }
        WidgetLayoutConfig widgetLayoutConfig2 = Intrinsics.m30301c(variant, enumC3058a.getValue()) ? new WidgetLayoutConfig(C1294o0.f5322B, C1294o0.f5321A, C1294o0.f5345s, 4, true, "Medium_V2", c.MEDIUM) : new WidgetLayoutConfig(C1294o0.f5351y, C1294o0.f5352z, C1294o0.f5345s, 3, true, "Medium_V1", c.MEDIUM);
        WidgetLayoutConfig widgetLayoutConfig3 = Intrinsics.m30301c(variant, enumC3058a.getValue()) ? new WidgetLayoutConfig(C1294o0.f5350x, C1294o0.f5349w, C1294o0.f5345s, 12, false, "Large_V2", c.LARGE) : new WidgetLayoutConfig(C1294o0.f5347u, C1294o0.f5348v, C1294o0.f5345s, 5, true, "Large_V1", c.LARGE);
        if (f10 <= dimension || f11 <= dimension2) {
            return f10 > dimension ? widgetLayoutConfig2 : widgetLayoutConfig;
        }
        return widgetLayoutConfig3;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final String m16158j(@NotNull String placeId, @NotNull String thumbnailUrl, @NotNull String variant) {
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        Intrinsics.checkNotNullParameter(variant, "variant");
        if (!Intrinsics.m30301c(variant, RecentlyPlayedWidgetHandler.EnumC3058a.V2.getValue())) {
            return "thumb_" + placeId;
        }
        return "thumb_" + placeId + "_" + thumbnailUrl.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public final void m16159k(Context context, WidgetLayoutConfig config, AppWidgetManager appWidgetManager, int appWidgetId) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), config.getEmptyLayoutId());
        remoteViews.setOnClickPendingIntent(C1291n0.f5311x, C1336h.m7066a().mo7420y() ? f12436a.m16155g(context, "empty", config.getTypeName()) : f12436a.m16156h(context, null, config.getTypeName()));
        int i10 = a.f12437a[config.getSize().ordinal()];
        if (i10 == 1) {
            remoteViews.setViewVisibility(C1291n0.f5309w, 0);
        } else if (i10 == 2) {
            remoteViews.setViewVisibility(C1291n0.f5309w, 8);
        } else if (i10 != 3) {
            throw new C13944l();
        }
        appWidgetManager.updateAppWidget(appWidgetId, remoteViews);
    }

    /* JADX INFO: renamed from: l */
    public final Object m16160l(Context context, RemoteViews remoteViews, WidgetLayoutConfig widgetLayoutConfig, JSONArray jSONArray, InterfaceC4681b<? super RemoteViews> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5662b(), new e(remoteViews, jSONArray, widgetLayoutConfig, context, null), interfaceC4681b);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: m */
    public final Object m16161m(String str, Context context, WidgetLayoutConfig widgetLayoutConfig, AppWidgetManager appWidgetManager, int i10, InterfaceC4681b<? super Unit> interfaceC4681b) throws JSONException {
        f fVar;
        RemoteViews remoteViews;
        if (interfaceC4681b instanceof f) {
            fVar = (f) interfaceC4681b;
            int i11 = fVar.f12473C;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                fVar.f12473C = i11 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC4681b);
            }
        } else {
            fVar = new f(interfaceC4681b);
        }
        f fVar2 = fVar;
        Object obj = fVar2.f12471A;
        Object objM24843e = C5447c.m24843e();
        int i12 = fVar2.f12473C;
        if (i12 == 0) {
            C13947o.m52701b(obj);
            RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), widgetLayoutConfig.getLayoutId());
            JSONArray jSONArray = new JSONArray(str);
            if (widgetLayoutConfig.getSize() == c.SMALL) {
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                fVar2.f12474t = C6015l.m26378a(str);
                fVar2.f12475u = C6015l.m26378a(context);
                fVar2.f12476v = C6015l.m26378a(widgetLayoutConfig);
                fVar2.f12477w = appWidgetManager;
                fVar2.f12478x = remoteViews2;
                fVar2.f12479y = C6015l.m26378a(jSONArray);
                fVar2.f12480z = i10;
                fVar2.f12473C = 1;
                if (m16162n(jSONObject, context, remoteViews2, widgetLayoutConfig, fVar2) != objM24843e) {
                    remoteViews = remoteViews2;
                    Unit unit = Unit.f28062a;
                }
            } else {
                fVar2.f12474t = C6015l.m26378a(str);
                fVar2.f12475u = C6015l.m26378a(context);
                fVar2.f12476v = C6015l.m26378a(widgetLayoutConfig);
                fVar2.f12477w = appWidgetManager;
                fVar2.f12478x = remoteViews2;
                fVar2.f12479y = C6015l.m26378a(jSONArray);
                fVar2.f12480z = i10;
                fVar2.f12473C = 2;
                if (m16160l(context, remoteViews2, widgetLayoutConfig, jSONArray, fVar2) != objM24843e) {
                    remoteViews = remoteViews2;
                }
            }
            return objM24843e;
        }
        if (i12 == 1) {
            i10 = fVar2.f12480z;
            remoteViews = (RemoteViews) fVar2.f12478x;
            appWidgetManager = (AppWidgetManager) fVar2.f12477w;
            C13947o.m52701b(obj);
            Unit unit2 = Unit.f28062a;
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = fVar2.f12480z;
            remoteViews = (RemoteViews) fVar2.f12478x;
            appWidgetManager = (AppWidgetManager) fVar2.f12477w;
            C13947o.m52701b(obj);
        }
        appWidgetManager.updateAppWidget(i10, remoteViews);
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: n */
    public final Object m16162n(JSONObject jSONObject, Context context, RemoteViews remoteViews, WidgetLayoutConfig widgetLayoutConfig, InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        g gVar;
        String strOptString;
        Object obj;
        Context context2;
        JSONObject jSONObject2;
        long j10;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i10 = gVar.f12483C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f12483C = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        g gVar2 = gVar;
        Object obj2 = gVar2.f12481A;
        Object objM24843e = C5447c.m24843e();
        int i11 = gVar2.f12483C;
        if (i11 == 0) {
            C13947o.m52701b(obj2);
            long jOptLong = jSONObject.optLong(PinShortcutHandler.EXTRA_PLACE_ID);
            String strOptString2 = jSONObject.optString("thumbnailUrl");
            strOptString = jSONObject.optString("name");
            Intrinsics.checkNotNull(strOptString2);
            gVar2.f12484t = jSONObject;
            gVar2.f12485u = context;
            gVar2.f12486v = remoteViews;
            gVar2.f12487w = widgetLayoutConfig;
            gVar2.f12488x = C6015l.m26378a(strOptString2);
            gVar2.f12489y = strOptString;
            gVar2.f12490z = jOptLong;
            gVar2.f12483C = 1;
            Object objM16154f = m16154f(context, jOptLong, strOptString2, gVar2);
            if (objM16154f == objM24843e) {
                return objM24843e;
            }
            obj = objM16154f;
            context2 = context;
            jSONObject2 = jSONObject;
            j10 = jOptLong;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = gVar2.f12490z;
            String str = (String) gVar2.f12489y;
            widgetLayoutConfig = (WidgetLayoutConfig) gVar2.f12487w;
            RemoteViews remoteViews2 = (RemoteViews) gVar2.f12486v;
            context2 = (Context) gVar2.f12485u;
            jSONObject2 = (JSONObject) gVar2.f12484t;
            C13947o.m52701b(obj2);
            strOptString = str;
            remoteViews = remoteViews2;
            obj = obj2;
        }
        remoteViews.setTextViewText(C1291n0.f5239A, strOptString);
        remoteViews.setImageViewBitmap(C1291n0.f5313y, (Bitmap) obj);
        remoteViews.setOnClickPendingIntent(C1291n0.f5314z, f12436a.m16156h(context2, C6005b.m26364d(j10), widgetLayoutConfig.getTypeName()));
        if (widgetLayoutConfig.getShowRating()) {
            remoteViews.setTextViewText(C1291n0.f5240B, context2.getString(C1303r0.f5411N1, jSONObject2.optString("rating")));
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        if (r1.m16161m(r14, r3, r4, r5, r6, r7) == r0) goto L40;
     */
    @Nullable
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m16163o(@NotNull AppWidgetManager appWidgetManager, @NotNull Context context, int i10, @NotNull WidgetLayoutConfig widgetLayoutConfig, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        h hVar;
        Object objM44534d;
        AppWidgetManager appWidgetManager2;
        Context context2;
        int i11;
        WidgetLayoutConfig widgetLayoutConfig2;
        Throwable th2;
        Context context3;
        WidgetLayoutConfig widgetLayoutConfig3;
        AppWidgetManager appWidgetManager3;
        int i12;
        Object objM52691b;
        Throwable thM52694e;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i13 = hVar.f12492B;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                hVar.f12492B = i13 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC4681b);
            }
        } else {
            hVar = new h(interfaceC4681b);
        }
        h hVar2 = hVar;
        Object obj = hVar2.f12499z;
        Object objM24843e = C5447c.m24843e();
        int i14 = hVar2.f12492B;
        if (i14 == 0) {
            C13947o.m52701b(obj);
            C11394c c11394c = new C11394c();
            hVar2.f12493t = appWidgetManager;
            hVar2.f12494u = context;
            hVar2.f12495v = widgetLayoutConfig;
            hVar2.f12497x = i10;
            hVar2.f12492B = 1;
            objM44534d = c11394c.m44534d(context, hVar2);
            if (objM44534d != objM24843e) {
            }
            return objM24843e;
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i12 = hVar2.f12497x;
            widgetLayoutConfig3 = (WidgetLayoutConfig) hVar2.f12495v;
            context3 = (Context) hVar2.f12494u;
            appWidgetManager3 = (AppWidgetManager) hVar2.f12493t;
            try {
                C13947o.m52701b(obj);
                objM52691b = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th3) {
                th2 = th3;
                C13946n.Companion companion = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            i11 = i12;
            widgetLayoutConfig2 = widgetLayoutConfig3;
            context2 = context3;
            appWidgetManager2 = appWidgetManager3;
            thM52694e = C13946n.m52694e(objM52691b);
            if (thM52694e != null) {
                if (thM52694e instanceof C11657g) {
                    throw thM52694e;
                }
                C9721q.m38946f("RecentlyPlayedWidgetUpdater", "Failed to load widget thumbnail from cache. Fallback to empty state", thM52694e);
                f12436a.m16159k(context2, widgetLayoutConfig2, appWidgetManager2, i11);
                C13946n.m52691b(Unit.f28062a);
            }
            return Unit.f28062a;
        }
        i10 = hVar2.f12497x;
        widgetLayoutConfig = (WidgetLayoutConfig) hVar2.f12495v;
        context = (Context) hVar2.f12494u;
        appWidgetManager = (AppWidgetManager) hVar2.f12493t;
        C13947o.m52701b(obj);
        objM44534d = ((C13946n) obj).getValue();
        appWidgetManager2 = appWidgetManager;
        context2 = context;
        i11 = i10;
        widgetLayoutConfig2 = widgetLayoutConfig;
        Throwable thM52694e2 = C13946n.m52694e(objM44534d);
        if (thM52694e2 != null) {
            if (!(thM52694e2 instanceof IOException)) {
                throw thM52694e2;
            }
            C9721q.m38946f("RecentlyPlayedWidgetUpdater", "Failed to read recently played data cache", thM52694e2);
            objM44534d = C13946n.m52691b(null);
        }
        if (C13946n.m52697h(objM44534d)) {
            try {
                String str = (String) objM44534d;
                if (str == null || str.length() == 0) {
                    f12436a.m16159k(context2, widgetLayoutConfig2, appWidgetManager2, i11);
                } else {
                    C3070a c3070a = f12436a;
                    hVar2.f12493t = appWidgetManager2;
                    hVar2.f12494u = context2;
                    hVar2.f12495v = widgetLayoutConfig2;
                    hVar2.f12496w = C6015l.m26378a(str);
                    hVar2.f12497x = i11;
                    hVar2.f12498y = 0;
                    hVar2.f12492B = 2;
                }
                context3 = context2;
                widgetLayoutConfig3 = widgetLayoutConfig2;
                appWidgetManager3 = appWidgetManager2;
                i12 = i11;
                objM52691b = C13946n.m52691b(Unit.f28062a);
            } catch (Throwable th4) {
                th2 = th4;
                context3 = context2;
                widgetLayoutConfig3 = widgetLayoutConfig2;
                appWidgetManager3 = appWidgetManager2;
                i12 = i11;
                C13946n.Companion companion2 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
            }
            i11 = i12;
            widgetLayoutConfig2 = widgetLayoutConfig3;
            context2 = context3;
            appWidgetManager2 = appWidgetManager3;
        } else {
            objM52691b = C13946n.m52691b(objM44534d);
        }
        thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            if (thM52694e instanceof C11657g) {
                throw thM52694e;
            }
            C9721q.m38946f("RecentlyPlayedWidgetUpdater", "Failed to load widget thumbnail from cache. Fallback to empty state", thM52694e);
            f12436a.m16159k(context2, widgetLayoutConfig2, appWidgetManager2, i11);
            C13946n.m52691b(Unit.f28062a);
        }
        return Unit.f28062a;
    }
}
