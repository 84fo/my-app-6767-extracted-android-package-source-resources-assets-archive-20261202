package no;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.C0792g;
import androidx.recyclerview.widget.RecyclerView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import lu.C7721k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4947c;
import p151g7.C5732i;
import p151g7.C5747p0;
import p151g7.C5748q;
import p265l6.InterfaceC7468s;
import p343oo.C9747b;
import p343oo.C9749d;
import p438s5.InterfaceC10880a;
import p571xq.C12934j;
import p571xq.C12935j0;
import p571xq.C12937k0;
import p571xq.C12950s;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p603yr.C13378g;
import p603yr.C13381h0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.collections.IndexedValue;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: no.z */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001GB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\b2\u0006\u0010'\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001c\u0010;\u001a\n 9*\u0004\u0018\u000108088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010:R\u001c\u0010>\u001a\b\u0012\u0004\u0012\u00020#0\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R0\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\b\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, m29992d2 = {"Lno/z;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/content/Context;", "context", "Ll6/s;", "imageLoader", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onClickAddButton", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "styles", "<init>", "(Landroid/content/Context;Ll6/s;Lkotlin/jvm/functions/Function0;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;)V", BuildConfig.FLAVOR, "position", "g", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "t", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "r", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "e", "()I", BuildConfig.FLAVOR, "addButtonEnabled", BuildConfig.FLAVOR, "Lno/e;", "documents", "K", "(ZLjava/util/List;)V", "Lno/z$a;", "G", "(ZLjava/util/List;)Ljava/util/List;", "Loo/d;", "binding", "F", "(Loo/d;)V", "Loo/b;", "E", "(Loo/b;)V", "d", "Ll6/s;", "getImageLoader", "()Ll6/s;", "Lkotlin/jvm/functions/Function0;", "getOnClickAddButton", "()Lkotlin/jvm/functions/Function0;", "f", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$DocumentStepStyle;", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "Landroid/view/LayoutInflater;", "inflater", "h", "Ljava/util/List;", "items", "Lkotlin/Function1;", "i", "Lkotlin/jvm/functions/Function1;", "getRemoveDocument", "()Lkotlin/jvm/functions/Function1;", "J", "(Lkotlin/jvm/functions/Function1;)V", "removeDocument", "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8924z extends RecyclerView.AbstractC0761h<RecyclerView.AbstractC0760g0> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onClickAddButton;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final StepStyles.DocumentStepStyle styles;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final LayoutInflater inflater;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public List<? extends a> items;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Function1<? super AbstractC8838e, Unit> removeDocument;

    /* JADX INFO: renamed from: no.z$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lno/z$a;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lno/z$a$a;", "Lno/z$a$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class a {

        /* JADX INFO: renamed from: no.z$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lno/z$a$a;", "Lno/z$a;", "<init>", "()V", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14191a extends a {
            public C14191a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: no.z$a$b */
        @Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0005\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m29992d2 = {"Lno/z$a$b;", "Lno/z$a;", "<init>", "()V", "Lno/e;", "a", "()Lno/e;", "document", "b", "Lno/z$a$b$a;", "Lno/z$a$b$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static abstract class b extends a {

            /* JADX INFO: renamed from: no.z$a$b$a, reason: collision with other inner class name and from toString */
            @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m29992d2 = {"Lno/z$a$b$a;", "Lno/z$a$b;", "Ljava/io/File;", "file", "Lno/e$a;", "document", BuildConfig.FLAVOR, "mimeType", "<init>", "(Ljava/io/File;Lno/e$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/File;", "c", "()Ljava/io/File;", "b", "Lno/e$a;", "()Lno/e$a;", "Ljava/lang/String;", "getMimeType", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class Local extends b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final File file;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                @NotNull
                public final AbstractC8838e.Local document;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                @Nullable
                public final String mimeType;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Local(@NotNull File file, @NotNull AbstractC8838e.Local document, @Nullable String str) {
                    super(null);
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(document, "document");
                    this.file = file;
                    this.document = document;
                    this.mimeType = str;
                }

                @Override // no.C8924z.a.b
                @NotNull
                /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
                public AbstractC8838e.Local mo36600a() {
                    return this.document;
                }

                @NotNull
                /* JADX INFO: renamed from: c, reason: from getter */
                public final File getFile() {
                    return this.file;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Local)) {
                        return false;
                    }
                    Local local = (Local) other;
                    return Intrinsics.m30301c(this.file, local.file) && Intrinsics.m30301c(this.document, local.document) && Intrinsics.m30301c(this.mimeType, local.mimeType);
                }

                public int hashCode() {
                    int iHashCode = ((this.file.hashCode() * 31) + this.document.hashCode()) * 31;
                    String str = this.mimeType;
                    return iHashCode + (str == null ? 0 : str.hashCode());
                }

                @NotNull
                public String toString() {
                    return "Local(file=" + this.file + ", document=" + this.document + ", mimeType=" + this.mimeType + ")";
                }
            }

            /* JADX INFO: renamed from: no.z$a$b$b, reason: collision with other inner class name and from toString */
            @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m29992d2 = {"Lno/z$a$b$b;", "Lno/z$a$b;", BuildConfig.FLAVOR, "remoteUrl", "filename", "Lno/e$b;", "document", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lno/e$b;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "Lno/e$b;", "()Lno/e$b;", "d", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class Remote extends b {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final String remoteUrl;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                @Nullable
                public final String filename;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                @NotNull
                public final AbstractC8838e.Remote document;

                /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
                @Nullable
                public final String mimeType;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Remote(@NotNull String remoteUrl, @Nullable String str, @NotNull AbstractC8838e.Remote document, @Nullable String str2) {
                    super(null);
                    Intrinsics.checkNotNullParameter(remoteUrl, "remoteUrl");
                    Intrinsics.checkNotNullParameter(document, "document");
                    this.remoteUrl = remoteUrl;
                    this.filename = str;
                    this.document = document;
                    this.mimeType = str2;
                }

                @Override // no.C8924z.a.b
                @NotNull
                /* JADX INFO: renamed from: b, reason: from getter and merged with bridge method [inline-methods] */
                public AbstractC8838e.Remote mo36600a() {
                    return this.document;
                }

                @Nullable
                /* JADX INFO: renamed from: c, reason: from getter */
                public final String getFilename() {
                    return this.filename;
                }

                @Nullable
                /* JADX INFO: renamed from: d, reason: from getter */
                public String getMimeType() {
                    return this.mimeType;
                }

                @NotNull
                /* JADX INFO: renamed from: e, reason: from getter */
                public final String getRemoteUrl() {
                    return this.remoteUrl;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Remote)) {
                        return false;
                    }
                    Remote remote = (Remote) other;
                    return Intrinsics.m30301c(this.remoteUrl, remote.remoteUrl) && Intrinsics.m30301c(this.filename, remote.filename) && Intrinsics.m30301c(this.document, remote.document) && Intrinsics.m30301c(this.mimeType, remote.mimeType);
                }

                public int hashCode() {
                    int iHashCode = this.remoteUrl.hashCode() * 31;
                    String str = this.filename;
                    int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.document.hashCode()) * 31;
                    String str2 = this.mimeType;
                    return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
                }

                @NotNull
                public String toString() {
                    return "Remote(remoteUrl=" + this.remoteUrl + ", filename=" + this.filename + ", document=" + this.document + ", mimeType=" + this.mimeType + ")";
                }
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public abstract AbstractC8838e mo36600a();

            public b() {
                super(null);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: no.z$b */
    @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m29992d2 = {"no/z$b", "Landroidx/recyclerview/widget/g$b;", BuildConfig.FLAVOR, "e", "()I", "d", "oldItemPosition", "newItemPosition", BuildConfig.FLAVOR, "b", "(II)Z", "a", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends C0792g.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<a> f34053a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<a> f34054b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends a> list, List<? extends a> list2) {
            this.f34053a = list;
            this.f34054b = list2;
        }

        @Override // androidx.recyclerview.widget.C0792g.b
        /* JADX INFO: renamed from: a */
        public boolean mo4612a(int oldItemPosition, int newItemPosition) {
            boolean zM30301c;
            a aVar = this.f34053a.get(oldItemPosition);
            a aVar2 = this.f34054b.get(newItemPosition);
            if (!mo4613b(oldItemPosition, newItemPosition)) {
                return false;
            }
            if (aVar instanceof a.C14191a) {
                zM30301c = Intrinsics.m30301c(aVar, aVar2);
            } else {
                if (!(aVar instanceof a.b)) {
                    throw new C13944l();
                }
                zM30301c = true;
            }
            return zM30301c;
        }

        @Override // androidx.recyclerview.widget.C0792g.b
        /* JADX INFO: renamed from: b */
        public boolean mo4613b(int oldItemPosition, int newItemPosition) {
            a aVar = this.f34053a.get(oldItemPosition);
            a aVar2 = this.f34054b.get(newItemPosition);
            if (aVar.getClass() != aVar2.getClass()) {
                return false;
            }
            if (aVar instanceof a.C14191a) {
                return true;
            }
            if (aVar instanceof a.b.Local) {
                String absolutePath = ((a.b.Local) aVar).getFile().getAbsolutePath();
                Intrinsics.m30302d(aVar2, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.document.DocumentTileAdapter.Item.DocumentItem.Local");
                return Intrinsics.m30301c(absolutePath, ((a.b.Local) aVar2).getFile().getAbsolutePath());
            }
            if (!(aVar instanceof a.b.Remote)) {
                throw new C13944l();
            }
            String remoteUrl = ((a.b.Remote) aVar).getRemoteUrl();
            Intrinsics.m30302d(aVar2, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.document.DocumentTileAdapter.Item.DocumentItem.Remote");
            return Intrinsics.m30301c(remoteUrl, ((a.b.Remote) aVar2).getRemoteUrl());
        }

        @Override // androidx.recyclerview.widget.C0792g.b
        /* JADX INFO: renamed from: d */
        public int mo4615d() {
            return this.f34054b.size();
        }

        @Override // androidx.recyclerview.widget.C0792g.b
        /* JADX INFO: renamed from: e */
        public int mo4616e() {
            return this.f34053a.size();
        }
    }

    public C8924z(@NotNull Context context, @NotNull InterfaceC7468s imageLoader, @NotNull Function0<Unit> onClickAddButton, @Nullable StepStyles.DocumentStepStyle documentStepStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(onClickAddButton, "onClickAddButton");
        this.imageLoader = imageLoader;
        this.onClickAddButton = onClickAddButton;
        this.styles = documentStepStyle;
        this.inflater = LayoutInflater.from(context);
        this.items = C7220p.m30215k();
    }

    /* JADX INFO: renamed from: H */
    public static final void m36593H(C8924z c8924z, View view) {
        c8924z.onClickAddButton.invoke();
    }

    /* JADX INFO: renamed from: I */
    public static final void m36594I(C8924z c8924z, a aVar, View view) {
        Function1<? super AbstractC8838e, Unit> function1 = c8924z.removeDocument;
        if (function1 != null) {
            function1.invoke(((a.b) aVar).mo36600a());
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m36595E(C9747b binding) {
        StepStyles.DocumentStepStyle documentStepStyle = this.styles;
        if (documentStepStyle == null) {
            return;
        }
        Double imagePreviewBorderRadius = documentStepStyle.getImagePreviewBorderRadius();
        if (imagePreviewBorderRadius != null) {
            binding.f36586c.setRadius((float) C12934j.m49514a(imagePreviewBorderRadius.doubleValue()));
        }
        Double imagePreviewBorderWidth = this.styles.getImagePreviewBorderWidth();
        if (imagePreviewBorderWidth != null) {
            binding.f36586c.setStrokeWidth((int) Math.ceil(C12934j.m49514a(imagePreviewBorderWidth.doubleValue())));
        }
        Integer imagePreviewBorderColor = this.styles.getImagePreviewBorderColor();
        if (imagePreviewBorderColor != null) {
            binding.f36586c.setStrokeColor(imagePreviewBorderColor.intValue());
        }
        Integer imagePreviewMainAreaFillColor = this.styles.getImagePreviewMainAreaFillColor();
        if (imagePreviewMainAreaFillColor != null) {
            binding.f36585b.setBackgroundColor(imagePreviewMainAreaFillColor.intValue());
        }
        ThemeableLottieAnimationView addButton = binding.f36585b;
        Intrinsics.checkNotNullExpressionValue(addButton, "addButton");
        C13378g.m51031m(addButton, this.styles.getImagePreviewPlusIconStrokeColor(), this.styles.getImagePreviewPlusIconFillColor(), null, null, new String[]{"#FFFFFF"}, new String[]{"#5B3FD3"}, null, new String[0], 68, null);
    }

    /* JADX INFO: renamed from: F */
    public final void m36596F(C9749d binding) {
        StepStyles.DocumentStepStyle documentStepStyle = this.styles;
        if (documentStepStyle == null) {
            return;
        }
        Integer strokeColorValue = documentStepStyle.getStrokeColorValue();
        if (strokeColorValue != null) {
            binding.f36602f.setIndicatorColor(strokeColorValue.intValue());
        }
        Integer fillColorValue = this.styles.getFillColorValue();
        if (fillColorValue != null) {
            binding.f36602f.setTrackColor(fillColorValue.intValue());
        }
        Integer imagePreviewCropAreaFillColor = this.styles.getImagePreviewCropAreaFillColor();
        if (imagePreviewCropAreaFillColor != null) {
            binding.f36600d.setBackgroundColor(imagePreviewCropAreaFillColor.intValue());
        }
        Double imagePreviewBorderRadius = this.styles.getImagePreviewBorderRadius();
        if (imagePreviewBorderRadius != null) {
            binding.f36598b.setRadius((float) C12934j.m49514a(imagePreviewBorderRadius.doubleValue()));
        }
        Double imagePreviewBorderWidth = this.styles.getImagePreviewBorderWidth();
        if (imagePreviewBorderWidth != null) {
            binding.f36598b.setStrokeWidth((int) Math.ceil(C12934j.m49514a(imagePreviewBorderWidth.doubleValue())));
        }
        Integer imagePreviewBorderColor = this.styles.getImagePreviewBorderColor();
        if (imagePreviewBorderColor != null) {
            binding.f36598b.setStrokeColor(imagePreviewBorderColor.intValue());
        }
        TextBasedComponentStyle imageNameStyleValue = this.styles.getImageNameStyleValue();
        if (imageNameStyleValue != null) {
            TextView filenameView = binding.f36599c;
            Intrinsics.checkNotNullExpressionValue(filenameView, "filenameView");
            C13381h0.m51043l(filenameView, imageNameStyleValue, null, 2, null);
        }
        Integer imagePreviewMainAreaFillColor = this.styles.getImagePreviewMainAreaFillColor();
        if (imagePreviewMainAreaFillColor != null) {
            binding.f36601e.setBackgroundColor(imagePreviewMainAreaFillColor.intValue());
        }
        ThemeableLottieAnimationView removeButton = binding.f36603g;
        Intrinsics.checkNotNullExpressionValue(removeButton, "removeButton");
        C13378g.m51031m(removeButton, this.styles.getImagePreviewXIconStrokeColor(), this.styles.getImagePreviewXIconFillColor(), null, null, new String[]{"#6B6D82"}, new String[]{"#FFFFFF"}, null, new String[0], 68, null);
    }

    /* JADX INFO: renamed from: G */
    public final List<a> m36597G(boolean addButtonEnabled, List<? extends AbstractC8838e> documents) {
        a.b remote;
        ArrayList arrayList = new ArrayList();
        for (AbstractC8838e abstractC8838e : documents) {
            if (abstractC8838e instanceof AbstractC8838e.Local) {
                AbstractC8838e.Local local = (AbstractC8838e.Local) abstractC8838e;
                File file = new File(local.getAbsoluteFilePath());
                remote = new a.b.Local(file, local, MimeTypeMap.getSingleton().getMimeTypeFromExtension(C7721k.m31878p(file)));
            } else {
                if (!(abstractC8838e instanceof AbstractC8838e.Remote)) {
                    throw new C13944l();
                }
                AbstractC8838e.Remote remote2 = (AbstractC8838e.Remote) abstractC8838e;
                remote = new a.b.Remote(remote2.getRemoteUrl(), remote2.getFilename(), remote2, MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(remote2.getRemoteUrl())));
            }
            arrayList.add(remote);
        }
        if (addButtonEnabled) {
            arrayList.add(new a.C14191a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: J */
    public final void m36598J(@Nullable Function1<? super AbstractC8838e, Unit> function1) {
        this.removeDocument = function1;
    }

    /* JADX INFO: renamed from: K */
    public final void m36599K(boolean addButtonEnabled, @NotNull List<? extends AbstractC8838e> documents) {
        Intrinsics.checkNotNullParameter(documents, "documents");
        List<a> listM36597G = m36597G(addButtonEnabled, documents);
        List<? extends a> list = this.items;
        C0792g.e eVarM4661b = C0792g.m4661b(new b(list, listM36597G));
        Intrinsics.checkNotNullExpressionValue(eVarM4661b, "calculateDiff(...)");
        this.items = listM36597G;
        eVarM4661b.m4673b(this);
        List<? extends a> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(obj, (a) obj);
        }
        for (IndexedValue indexedValue : CollectionsKt.m30020S0(listM36597G)) {
            int index = indexedValue.getIndex();
            a aVar = (a) indexedValue.m30057b();
            a aVar2 = (a) linkedHashMap.get(aVar);
            if ((aVar2 instanceof a.b.Local) && (aVar instanceof a.b.Local)) {
                a.b.Local local = (a.b.Local) aVar;
                if (((a.b.Local) aVar2).mo36600a().getUploadProgress() != local.mo36600a().getUploadProgress()) {
                    if (local.mo36600a().getUploadProgress() == 100) {
                        m4222k(index);
                    } else {
                        m4223l(index, Unit.f28062a);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: e */
    public int mo4216e() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: g */
    public int mo4218g(int position) {
        a aVar = this.items.get(position);
        if (aVar instanceof a.C14191a) {
            return C8837d3.f33675c;
        }
        if (aVar instanceof a.b) {
            return C8837d3.f33676d;
        }
        throw new C13944l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    /* JADX INFO: renamed from: r */
    public void mo4229r(@NotNull RecyclerView.AbstractC0760g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final a aVar = this.items.get(position);
        if (aVar instanceof a.C14191a) {
            ((C9747b) C12937k0.m49523a(holder)).f36585b.setOnClickListener(new View.OnClickListener() { // from class: no.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C8924z.m36593H(this.f33995a, view);
                }
            });
            return;
        }
        if (!(aVar instanceof a.b)) {
            throw new C13944l();
        }
        C9749d c9749d = (C9749d) C12937k0.m49523a(holder);
        c9749d.f36603g.setOnClickListener(new View.OnClickListener() { // from class: no.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8924z.m36594I(this.f34011a, aVar, view);
            }
        });
        ImageView imageView = c9749d.f36600d;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C4947c.m23716a(imageView);
        c9749d.f36600d.setImageDrawable(null);
        a.b bVar = (a.b) aVar;
        if (bVar instanceof a.b.Local) {
            a.b.Local local = (a.b.Local) aVar;
            c9749d.f36600d.setVisibility(local.mo36600a().getUploadProgress() < 100 ? 4 : 0);
            c9749d.f36603g.setVisibility(8);
            c9749d.f36599c.setText(local.getFile().getName());
            c9749d.f36602f.setVisibility(local.mo36600a().getUploadProgress() < 100 ? 0 : 8);
            c9749d.f36602f.setProgress(local.mo36600a().getUploadProgress());
            return;
        }
        if (!(bVar instanceof a.b.Remote)) {
            throw new C13944l();
        }
        c9749d.f36600d.setVisibility(0);
        a.b.Remote remote = (a.b.Remote) aVar;
        if (Intrinsics.m30301c(remote.getMimeType(), "application/pdf")) {
            ImageView imageView2 = c9749d.f36600d;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            Integer numValueOf = Integer.valueOf(C12950s.f47501m);
            InterfaceC7468s interfaceC7468s = this.imageLoader;
            ImageRequest.a aVarM50342q = C13151j.m50342q(new ImageRequest.a(imageView2.getContext()).m50267c(numValueOf), imageView2);
            aVarM50342q.m50282s(100, 100);
            interfaceC7468s.mo31125d(aVarM50342q.m50266b());
        } else {
            ImageView imageView3 = c9749d.f36600d;
            Intrinsics.checkNotNullExpressionValue(imageView3, "imageView");
            String remoteUrl = remote.getRemoteUrl();
            InterfaceC7468s interfaceC7468s2 = this.imageLoader;
            ImageRequest.a aVarM50342q2 = C13151j.m50342q(new ImageRequest.a(imageView3.getContext()).m50267c(remoteUrl), imageView3);
            C13150i.m50317c(aVarM50342q2, true);
            C13151j.m50329d(aVarM50342q2, 100);
            aVarM50342q2.m50282s(500, 500);
            interfaceC7468s2.mo31125d(aVarM50342q2.m50266b());
        }
        c9749d.f36602f.setVisibility(8);
        c9749d.f36603g.setVisibility(0);
        c9749d.f36599c.setText(remote.getFilename());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0761h
    @NotNull
    /* JADX INFO: renamed from: t */
    public RecyclerView.AbstractC0760g0 mo4231t(@NotNull ViewGroup parent, int viewType) {
        C5732i c5732iM25893b;
        C5732i c5732iM25893b2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = this.inflater.inflate(viewType, parent, false);
        if (viewType == C8837d3.f33675c) {
            C9747b c9747bM39068a = C9747b.m39068a(viewInflate);
            Intrinsics.checkNotNullExpressionValue(c9747bM39068a, "bind(...)");
            C12935j0 c12935j0 = new C12935j0(c9747bM39068a);
            C5747p0<C5732i> c5747p0M25927x = C5748q.m25927x(((C9747b) c12935j0.m49521N()).getRoot().getContext(), C8842e3.f33689a);
            if (c5747p0M25927x != null && (c5732iM25893b2 = c5747p0M25927x.m25893b()) != null) {
                ((C9747b) c12935j0.m49521N()).f36585b.setComposition(c5732iM25893b2);
            }
            InterfaceC10880a interfaceC10880aM49521N = c12935j0.m49521N();
            Intrinsics.checkNotNullExpressionValue(interfaceC10880aM49521N, "<get-binding>(...)");
            m36595E((C9747b) interfaceC10880aM49521N);
            return c12935j0;
        }
        if (viewType != C8837d3.f33676d) {
            throw new IllegalStateException(("Unknown view type " + viewType).toString());
        }
        C9749d c9749dM39073a = C9749d.m39073a(viewInflate);
        Intrinsics.checkNotNullExpressionValue(c9749dM39073a, "bind(...)");
        C12935j0 c12935j1 = new C12935j0(c9749dM39073a);
        C5747p0<C5732i> c5747p0M25927x2 = C5748q.m25927x(((C9749d) c12935j1.m49521N()).getRoot().getContext(), C8842e3.f33690b);
        if (c5747p0M25927x2 != null && (c5732iM25893b = c5747p0M25927x2.m25893b()) != null) {
            ((C9749d) c12935j1.m49521N()).f36603g.setComposition(c5732iM25893b);
        }
        InterfaceC10880a interfaceC10880aM49521N2 = c12935j1.m49521N();
        Intrinsics.checkNotNullExpressionValue(interfaceC10880aM49521N2, "<get-binding>(...)");
        m36596F((C9749d) interfaceC10880aM49521N2);
        return c12935j1;
    }
}
