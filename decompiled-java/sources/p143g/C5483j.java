package p143g;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p158h.C6066e;
import p158h.C6067f;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.j */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u000e\u0010\u001f\"\u0004\b \u0010!R*\u0010%\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR*\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010'\u001a\u0004\b\u0006\u0010(\"\u0004\b)\u0010*R.\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u0005\u001a\u0004\u0018\u00010,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b\u001d\u0010/\"\u0004\b0\u00101¨\u00062"}, m29992d2 = {"Lg/j;", BuildConfig.FLAVOR, "<init>", "()V", "Lh/f$h;", "value", "a", "Lh/f$h;", "e", "()Lh/f$h;", "m", "(Lh/f$h;)V", "mediaType", BuildConfig.FLAVOR, "b", "I", "c", "()I", "k", "(I)V", "maxItems", BuildConfig.FLAVOR, "Z", "g", "()Z", "n", "(Z)V", "isOrderedSelection", "Lh/f$b;", "d", "Lh/f$b;", "()Lh/f$b;", "j", "(Lh/f$b;)V", "defaultTab", "f", "i", "isCustomAccentColorApplied", BuildConfig.FLAVOR, "J", "()J", "h", "(J)V", "accentColor", "Lh/f$e;", "mediaCapabilitiesForTranscoding", "Lh/f$e;", "()Lh/f$e;", "l", "(Lh/f$e;)V", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C5483j {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isOrderedSelection;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isCustomAccentColorApplied;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long accentColor;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C6067f.h mediaType = C6067f.c.f23345a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int maxItems = C6066e.INSTANCE.m26541a();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C6067f.b defaultTab = C6067f.b.a.f23343a;

    /* JADX INFO: renamed from: g.j$a */
    @Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m29992d2 = {"Lg/j$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lh/f$h;", "mediaType", "d", "(Lh/f$h;)Lg/j$a;", BuildConfig.FLAVOR, "maxItems", "c", "(I)Lg/j$a;", BuildConfig.FLAVOR, "isOrderedSelection", "e", "(Z)Lg/j$a;", "Lh/f$b;", "defaultTab", "b", "(Lh/f$b;)Lg/j$a;", "Lg/j;", "a", "()Lg/j;", "Lh/f$h;", "I", "Z", "Lh/f$b;", "isCustomAccentColorApplied", BuildConfig.FLAVOR, "f", "J", "accentColor", "activity"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean isOrderedSelection;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean isCustomAccentColorApplied;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public long accentColor;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public C6067f.h mediaType = C6067f.c.f23345a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int maxItems = C6066e.INSTANCE.m26541a();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C6067f.b defaultTab = C6067f.b.a.f23343a;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C5483j m25002a() {
            C5483j c5483j = new C5483j();
            c5483j.m25000m(this.mediaType);
            c5483j.m24998k(this.maxItems);
            c5483j.m25001n(this.isOrderedSelection);
            c5483j.m24997j(this.defaultTab);
            c5483j.m24996i(this.isCustomAccentColorApplied);
            c5483j.m24995h(this.accentColor);
            c5483j.m24999l(null);
            return c5483j;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final a m25003b(@NotNull C6067f.b defaultTab) {
            Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
            this.defaultTab = defaultTab;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final a m25004c(int maxItems) {
            this.maxItems = maxItems;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final a m25005d(@NotNull C6067f.h mediaType) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            this.mediaType = mediaType;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final a m25006e(boolean isOrderedSelection) {
            this.isOrderedSelection = isOrderedSelection;
            return this;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAccentColor() {
        return this.accentColor;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C6067f.b getDefaultTab() {
        return this.defaultTab;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMaxItems() {
        return this.maxItems;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final C6067f.e m24991d() {
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C6067f.h getMediaType() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsCustomAccentColorApplied() {
        return this.isCustomAccentColorApplied;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsOrderedSelection() {
        return this.isOrderedSelection;
    }

    /* JADX INFO: renamed from: h */
    public final void m24995h(long j10) {
        this.accentColor = j10;
    }

    /* JADX INFO: renamed from: i */
    public final void m24996i(boolean z10) {
        this.isCustomAccentColorApplied = z10;
    }

    /* JADX INFO: renamed from: j */
    public final void m24997j(@NotNull C6067f.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.defaultTab = bVar;
    }

    /* JADX INFO: renamed from: k */
    public final void m24998k(int i10) {
        this.maxItems = i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m24999l(@Nullable C6067f.e eVar) {
    }

    /* JADX INFO: renamed from: m */
    public final void m25000m(@NotNull C6067f.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.mediaType = hVar;
    }

    /* JADX INFO: renamed from: n */
    public final void m25001n(boolean z10) {
        this.isOrderedSelection = z10;
    }
}
