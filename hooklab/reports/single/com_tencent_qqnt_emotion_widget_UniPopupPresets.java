package com.tencent.qqnt.emotion.widget;

import com.tencent.mobileqq.emoticonview.searchemo.dialog.SearchEmoticonDialog;
import com.tencent.mobileqq.qfix.redirect.IPatchRedirector;
import com.tencent.mobileqq.qfix.redirect.PatchRedirectCenter;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
public final class UniPopupPresets {
    static IPatchRedirector $redirector_;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final UniPopupPresets f444243a;

    static {
        IPatchRedirector redirector = PatchRedirectCenter.getRedirector(35408);
        $redirector_ = redirector;
        if (redirector == null || !redirector.hasPatch((short) 7)) {
            f444243a = new UniPopupPresets();
        } else {
            redirector.redirect((short) 7);
        }
    }

    UniPopupPresets() {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector == null || !iPatchRedirector.hasPatch((short) 1)) {
            return;
        }
        iPatchRedirector.redirect((short) 1, (Object) this);
    }

    @NotNull
    public final s a(@NotNull x preview, @Nullable final Function0<Unit> function0, @Nullable final Function0<Unit> function1, @Nullable final Function0<Unit> function2) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 2)) {
            return (s) iPatchRedirector.redirect((short) 2, this, preview, function0, function1, function2);
        }
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new s(TemplateType.A, preview, null, null, null, CollectionsKt.listOf((Object[]) new c[]{new c("moveToFront", "移到最前", null, null, true, null, null, null, 236, null), new c("delete", "删除", null, null, true, null, null, new d("确认删除", null, null, null, null, null, null, 126, null), 108, null)}), new Function2<String, Boolean, Unit>(function0, function1, function2) { // from class: com.tencent.qqnt.emotion.widget.UniPopupPresets$templateA$1
            static IPatchRedirector $redirector_;
            final /* synthetic */ Function0<Unit> $onConfirmDelete;
            final /* synthetic */ Function0<Unit> $onDelete;
            final /* synthetic */ Function0<Unit> $onMoveToFront;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.$onMoveToFront = function0;
                this.$onDelete = function1;
                this.$onConfirmDelete = function2;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, this, function0, function1, function2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo4invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String id5, boolean z16) {
                Function0<Unit> function3;
                Function0<Unit> function4;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    iPatchRedirector2.redirect((short) 2, this, id5, Boolean.valueOf(z16));
                    return;
                }
                Intrinsics.checkNotNullParameter(id5, "id");
                if (Intrinsics.areEqual(id5, "moveToFront")) {
                    if (z16 || (function4 = this.$onMoveToFront) == null) {
                        return;
                    }
                    function4.invoke();
                    return;
                }
                if (Intrinsics.areEqual(id5, "delete")) {
                    if (z16) {
                        function3 = this.$onConfirmDelete;
                        if (function3 == null) {
                            return;
                        }
                    } else {
                        function3 = this.$onDelete;
                        if (function3 == null) {
                            return;
                        }
                    }
                    function3.invoke();
                }
            }
        }, null, 156, null);
    }

    @NotNull
    public final s b(@NotNull x preview, boolean z16, @Nullable final Function0<Unit> function0) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 3)) {
            return (s) iPatchRedirector.redirect((short) 3, this, preview, Boolean.valueOf(z16), function0);
        }
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new s(TemplateType.B, preview, null, null, null, CollectionsKt.listOf(new c("save", SearchEmoticonDialog.SAVE_EMOTICON, null, null, z16, null, null, null, 236, null)), new Function2<String, Boolean, Unit>(function0) { // from class: com.tencent.qqnt.emotion.widget.UniPopupPresets$templateB$1
            static IPatchRedirector $redirector_;
            final /* synthetic */ Function0<Unit> $onSave;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.$onSave = function0;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, (Object) this, (Object) function0);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo4invoke(String str, Boolean bool) {
                invoke(str, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String id5, boolean z17) {
                Function0<Unit> function1;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    iPatchRedirector2.redirect((short) 2, this, id5, Boolean.valueOf(z17));
                    return;
                }
                Intrinsics.checkNotNullParameter(id5, "id");
                if (!Intrinsics.areEqual(id5, "save") || (function1 = this.$onSave) == null) {
                    return;
                }
                function1.invoke();
            }
        }, null, 156, null);
    }

    @NotNull
    public final s c(@NotNull x preview) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 5)) {
            return (s) iPatchRedirector.redirect((short) 5, (Object) this, (Object) preview);
        }
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new s(TemplateType.D, preview, null, null, null, CollectionsKt.emptyList(), null, null, 156, null);
    }

    @NotNull
    public final s d(@NotNull x preview, @Nullable String str, @Nullable final Function0<Unit> function0, @Nullable final Function0<Unit> function1, @Nullable final Function0<Unit> function2) {
        IPatchRedirector iPatchRedirector = $redirector_;
        if (iPatchRedirector != null && iPatchRedirector.hasPatch((short) 6)) {
            return (s) iPatchRedirector.redirect((short) 6, this, preview, str, function0, function1, function2);
        }
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new s(TemplateType.E, preview, str, null, null, CollectionsKt.listOf((Object[]) new c[]{new c("moveToFront", "移到最前", null, null, true, null, null, null, 236, null), new c("delete", "删除", null, null, true, null, null, new d("确认删除", null, null, null, null, null, null, 126, null), 108, null)}), new Function2<String, Boolean, Unit>(function0, function1, function2) { // from class: com.tencent.qqnt.emotion.widget.UniPopupPresets$templateE$1
            static IPatchRedirector $redirector_;
            final /* synthetic */ Function0<Unit> $onConfirmDelete;
            final /* synthetic */ Function0<Unit> $onDelete;
            final /* synthetic */ Function0<Unit> $onMoveToFront;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.$onMoveToFront = function0;
                this.$onDelete = function1;
                this.$onConfirmDelete = function2;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 == null || !iPatchRedirector2.hasPatch((short) 1)) {
                    return;
                }
                iPatchRedirector2.redirect((short) 1, this, function0, function1, function2);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo4invoke(String str2, Boolean bool) {
                invoke(str2, bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull String id5, boolean z16) {
                Function0<Unit> function3;
                Function0<Unit> function4;
                IPatchRedirector iPatchRedirector2 = $redirector_;
                if (iPatchRedirector2 != null && iPatchRedirector2.hasPatch((short) 2)) {
                    iPatchRedirector2.redirect((short) 2, this, id5, Boolean.valueOf(z16));
                    return;
                }
                Intrinsics.checkNotNullParameter(id5, "id");
                if (Intrinsics.areEqual(id5, "moveToFront")) {
                    if (z16 || (function4 = this.$onMoveToFront) == null) {
                        return;
                    }
                    function4.invoke();
                    return;
                }
                if (Intrinsics.areEqual(id5, "delete")) {
                    if (z16) {
                        function3 = this.$onConfirmDelete;
                        if (function3 == null) {
                            return;
                        }
                    } else {
                        function3 = this.$onDelete;
                        if (function3 == null) {
                            return;
                        }
                    }
                    function3.invoke();
                }
            }
        }, null, 152, null);
    }
}
