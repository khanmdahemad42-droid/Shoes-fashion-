package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.R

enum class ShoeSilhouette(val label: String) {
    HIGH_TOP("Mid & High-Tops"),
    LOW_TOP("Low-Tops"),
    CANVAS("Canvas Classics")
}

enum class CatalogFilter(val label: String) {
    ALL("All Editions (10)"),
    HIGH_TOP("Mid & High-Tops (5)"),
    LOW_TOP("Low-Tops (4)"),
    CANVAS("Canvas Classics (1)"),
    OPEN("Open Slots (8)")
}

enum class CatalogSort(val label: String) {
    FEATURED("Featured"),
    PRICE_ASC("Price: Low to High"),
    PRICE_DESC("Price: High to Low"),
    SCARCITY("Lowest Stock First")
}

enum class HeroAngle(val label: String, @DrawableRes val drawableRes: Int, val caption: String) {
    STUDIO("Studio", R.drawable.img_solaris_hightop, "Solaris High-Top studio side view"),
    ON_FOOT("Botanica", R.drawable.img_botanica_sketch, "Artist workbench & sketchbook view"),
    BRUSHWORK("Brushwork", R.drawable.img_brushwork_detail, "Close-up geometric brushwork detail")
}

data class ShoeEdition(
    val order: Int,
    val id: String,
    val title: String,
    val artistLine: String,
    val categoryTag: String,
    val silhouette: ShoeSilhouette,
    val priceUsd: Int,
    val remainingCount: Int,
    val batchTotal: Int,
    val stockBadge: String,
    val sizeRange: String,
    val isWaitlist: Boolean,
    val description: String,
    val colorway: String,
    val materials: String,
    val fitNote: String,
    val highlightTag: String,
    val ratingText: String?,
    val paletteSwatches: List<Color>,
    val tags: List<String>,
    @DrawableRes val localDrawable: Int,
    val remoteImageUrl: String? = null
)

data class LookbookEntry(
    val wearerName: String,
    val sizeBadge: String,
    val quote: String,
    val footerMeta: String,
    val editionTitle: String,
    @DrawableRes val localDrawable: Int,
    val remoteImageUrl: String? = null
)

data class SizingRow(
    val usSize: String,
    val euSize: String,
    val footCm: String,
    val recommendation: String
)

data class WearerReview(
    val reviewer: String,
    val edition: String,
    val sizeWorn: String,
    val rating: Int,
    val monthsWorn: String,
    val comment: String
)

data class SlotReservation(
    val refCode: String,
    val collectorName: String,
    val subject: String,
    val shoeSize: String,
    val sealFinish: String,
    val heelInitials: String,
    val email: String,
    val notes: String,
    val totalUsd: Int?,
    val createdLabel: String
)

object StudioCatalogRepository {

    val availableSizes = listOf(
        "US 7 (EU 40)",
        "US 8 (EU 41)",
        "US 8.5 (EU 42)",
        "US 9 (EU 42.5)",
        "US 9.5 (EU 43)",
        "US 10 (EU 44)",
        "US 11 (EU 45)",
        "US 12 (EU 46)"
    )

    val sealOptions = listOf(
        "Matte Acrylic Seal (Included)",
        "Satin Gallery Varnish (Included)"
    )

    val editions: List<ShoeEdition> = listOf(
        ShoeEdition(
            order = 1,
            id = "ED-021",
            title = "Jordan 4 SB Navy & Gum",
            artistLine = "Studio Archive",
            categoryTag = "MID / HIGH-TOP · STUDIO ARCHIVE",
            silhouette = ShoeSilhouette.HIGH_TOP,
            priceUsd = 360,
            remainingCount = 4,
            batchTotal = 10,
            stockBadge = "NEW · ED-021 · 4 OF 10 LEFT",
            sizeRange = "US 7 – US 12",
            isWaitlist = false,
            description = "Summit white tumbled leather with brushed neutral-grey suede mudguard, midnight navy wing eyelets, red Jumpman tongue badge, and gum rubber outsole.",
            colorway = "Summit White / Midnight Navy / Neutral Grey / Gum Yellow / Varsity Red Jumpman",
            materials = "Tumbled white leather upper, brushed grey suede toe mudguard, breathable quarter-panel netting, molded navy wing eyelets, visible heel Air unit, and gum rubber outsole",
            fitNote = "True to size; padded collar and forefoot suede break in smoothly after 1–2 wears",
            highlightTag = "Visible Air Cushion",
            ratingText = "4.9 (24)",
            paletteSwatches = listOf(Color(0xFFF6F6F4), Color(0xFF1A2B4C), Color(0xFF9C9A96), Color(0xFFC38D4F), Color(0xFFB71C1C)),
            tags = listOf("Leather & Suede", "Gum Outsole", "True to size"),
            localDrawable = R.drawable.img_aj4_midnight_navy
        ),
        ShoeEdition(
            order = 2,
            id = "ED-014",
            title = "Solaris High-Top",
            artistLine = "Maya Lin",
            categoryTag = "HIGH-TOP · MAYA LIN",
            silhouette = ShoeSilhouette.HIGH_TOP,
            priceUsd = 320,
            remainingCount = 6,
            batchTotal = 15,
            stockBadge = "ED-014 · 6 OF 15 LEFT",
            sizeRange = "US 7 – US 12",
            isWaitlist = false,
            description = "Botanical and solar-yellow geometric ink brushwork on full-grain white calfskin, heat-set at 260°F for zero crease cracking.",
            colorway = "Chalk White / Solar Yellow / Charcoal Ink",
            materials = "Full-grain white calfskin leather, flexible acrylic ink layers, weatherproof gallery varnish",
            fitNote = "True to US size; supple collar breaks in after two wears",
            highlightTag = "4.9 (38) · Studio Flagship",
            ratingText = "4.9 (38)",
            paletteSwatches = listOf(Color(0xFFFFFFFF), Color(0xFFFFF200), Color(0xFF111314)),
            tags = listOf("Full-Grain Calfskin", "Heat-Cured Ink", "True to size"),
            localDrawable = R.drawable.img_solaris_hightop
        ),
        ShoeEdition(
            order = 3,
            id = "ED-016",
            title = "Mural Bloom Low",
            artistLine = "Maya Lin",
            categoryTag = "LOW-TOP · MAYA LIN",
            silhouette = ShoeSilhouette.LOW_TOP,
            priceUsd = 310,
            remainingCount = 5,
            batchTotal = 12,
            stockBadge = "ED-016 · 5 OF 12 LEFT",
            sizeRange = "US 7 – US 11",
            isWaitlist = false,
            description = "Intricate multi-color line illustrations wrapping quarter panels and heel counters on crisp leather.",
            colorway = "Crisp White / Botanical Multi-Ink",
            materials = "Full-grain white leather, multi-color hand-drawn botanical mural, Matte or Satin weatherproof varnish",
            fitNote = "True to US size with cushioned court footbed",
            highlightTag = "Matte / Satin Seal",
            ratingText = "4.8 (19)",
            paletteSwatches = listOf(Color(0xFFFFFFFF), Color(0xFFE05263), Color(0xFF2D936C), Color(0xFFFFD166)),
            tags = listOf("Multi-Color Mural", "Court Leather"),
            localDrawable = R.drawable.img_brushwork_detail,
            remoteImageUrl = "https://images.unsplash.com/photo-1755389377889-5e49692f6a11?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        ),
        ShoeEdition(
            order = 4,
            id = "ED-017",
            title = "Street Tag Court Low",
            artistLine = "Kaito Sato",
            categoryTag = "LOW-TOP · KAITO SATO",
            silhouette = ShoeSilhouette.LOW_TOP,
            priceUsd = 335,
            remainingCount = 4,
            batchTotal = 10,
            stockBadge = "ED-017 · 4 OF 10 LEFT",
            sizeRange = "US 8 – US 12",
            isWaitlist = false,
            description = "Vibrant hand-sprayed gradients and fine ink outlines built on a cushioned wide-friendly court sole.",
            colorway = "Chalk White / Neon Spectrum / Obsidian Ink",
            materials = "White leather court silhouette, hand-sprayed gradients with heat-cured ink outlines",
            fitNote = "Wide-friendly forefoot; half-size down only for very narrow feet",
            highlightTag = "Wide-friendly",
            ratingText = "4.9 (21)",
            paletteSwatches = listOf(Color(0xFFFFFFFF), Color(0xFF00B4D8), Color(0xFFFF6B6B), Color(0xFF111314)),
            tags = listOf("Wide-Friendly", "Airbrush & Ink"),
            localDrawable = R.drawable.img_brushwork_detail,
            remoteImageUrl = "https://images.unsplash.com/photo-1755389462683-f672b9c0ca9d?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        ),
        ShoeEdition(
            order = 5,
            id = "ED-018",
            title = "Crimson & Ochre Tag",
            artistLine = "Elena Vance",
            categoryTag = "LOW-TOP · ELENA VANCE",
            silhouette = ShoeSilhouette.LOW_TOP,
            priceUsd = 350,
            remainingCount = 2,
            batchTotal = 8,
            stockBadge = "ED-018 · 2 OF 8 LEFT",
            sizeRange = "US 7 – US 12",
            isWaitlist = false,
            description = "Bold cadmium-yellow and vermilion brush script across toe boxes and side panels. Smallest batch of the drop.",
            colorway = "Vermilion Red / Cadmium Yellow / Chalk",
            materials = "Smooth tumbled calfskin, high-pigment flexible acrylic script, 3-angle proof included",
            fitNote = "True to US size; low-cut collar clears ankle bone cleanly",
            highlightTag = "Almost sold out",
            ratingText = "5.0 (14)",
            paletteSwatches = listOf(Color(0xFFD62828), Color(0xFFF77F00), Color(0xFFFFF200), Color(0xFFFFFFFF)),
            tags = listOf("Batch of 8", "Brush Script"),
            localDrawable = R.drawable.img_solaris_hightop,
            remoteImageUrl = "https://images.unsplash.com/photo-1787008231761-ce670792908a?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        ),
        ShoeEdition(
            order = 6,
            id = "ED-020",
            title = "Emerald Charm Platform",
            artistLine = "Kaito Sato",
            categoryTag = "LOW-TOP · KAITO SATO",
            silhouette = ShoeSilhouette.LOW_TOP,
            priceUsd = 325,
            remainingCount = 5,
            batchTotal = 12,
            stockBadge = "ED-020 · 5 OF 12 LEFT",
            sizeRange = "US 7 – US 11",
            isWaitlist = false,
            description = "Emerald-green and crisp white leather on an elevated platform sole, finished with raw-edge trim and a removable silver charm chain.",
            colorway = "Emerald Green / Crisp White / Jet Black / Sterling Hardware",
            materials = "Pebbled leather panels, elevated platform cupsole, removable silver charm chain hardware",
            fitNote = "True to US size with added 32mm platform cushion",
            highlightTag = "Includes silver chain",
            ratingText = "4.9 (17)",
            paletteSwatches = listOf(Color(0xFF0B6E4F), Color(0xFFFFFFFF), Color(0xFF111314), Color(0xFFC0C5CE)),
            tags = listOf("Platform Sole", "Silver Chain"),
            localDrawable = R.drawable.img_emerald_charm
        ),
        ShoeEdition(
            order = 7,
            id = "ED-012",
            title = "Botanica Sketch High",
            artistLine = "Priya & Maya",
            categoryTag = "HIGH-TOP · PRIYA & MAYA",
            silhouette = ShoeSilhouette.HIGH_TOP,
            priceUsd = 340,
            remainingCount = 3,
            batchTotal = 10,
            stockBadge = "ED-012 · 3 OF 10 LEFT",
            sizeRange = "US 7 – US 11",
            isWaitlist = false,
            description = "Fine-liner botanical linework layered over muted olive and raw cream panels on supple calfskin.",
            colorway = "Muted Olive / Raw Cream / Fine-Liner Black",
            materials = "Full-grain calfskin, fine-liner botanical ink sketches, Matte Acrylic Seal",
            fitNote = "True to US size; flexible toe box prevents ink stiffness",
            highlightTag = "Matte Acrylic Seal",
            ratingText = "5.0 (27)",
            paletteSwatches = listOf(Color(0xFF6B705C), Color(0xFFE8E3C5), Color(0xFF1A1C1D)),
            tags = listOf("Botanical Ink", "Olive Calfskin"),
            localDrawable = R.drawable.img_botanica_sketch
        ),
        ShoeEdition(
            order = 8,
            id = "ED-019",
            title = "Cobalt Wash High",
            artistLine = "Kaito Sato",
            categoryTag = "HIGH-TOP · KAITO SATO",
            silhouette = ShoeSilhouette.HIGH_TOP,
            priceUsd = 305,
            remainingCount = 7,
            batchTotal = 15,
            stockBadge = "ED-019 · 7 OF 15 LEFT",
            sizeRange = "US 7 – US 12",
            isWaitlist = false,
            description = "Minimalist cobalt-blue watercolor washes along crisp white leather collars and heel tabs.",
            colorway = "Chalk White / Cobalt Wash",
            materials = "Smooth white leather, layered translucent cobalt glaze, Satin Gallery Varnish",
            fitNote = "True to US size; medium-width court last",
            highlightTag = "Satin Gallery Varnish",
            ratingText = "4.8 (16)",
            paletteSwatches = listOf(Color(0xFFF9F9FA), Color(0xFF1D4ED8), Color(0xFF93C5FD)),
            tags = listOf("Cobalt Wash", "Satin Varnish"),
            localDrawable = R.drawable.img_aj4_midnight_navy,
            remoteImageUrl = "https://images.unsplash.com/photo-1770887614743-79d088f6070b?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        ),
        ShoeEdition(
            order = 9,
            id = "ED-013",
            title = "Fern & Chalk High",
            artistLine = "Priya S.",
            categoryTag = "HIGH-TOP · PRIYA S.",
            silhouette = ShoeSilhouette.HIGH_TOP,
            priceUsd = 315,
            remainingCount = 99,
            batchTotal = 10,
            stockBadge = "ED-013 · ARCHIVE WAITLIST",
            sizeRange = "US 7 – US 12",
            isWaitlist = true,
            description = "Forest-green hand-glazed panels paired with chalk-white midsoles. Next studio run opens Jan 2027.",
            colorway = "Fern Green / Chalk White",
            materials = "Full-grain leather with hand-glazed forest panels and archival varnish",
            fitNote = "True to US size; priority waitlist for Jan 2027 studio batch",
            highlightTag = "Next run: Jan 2027",
            ratingText = "4.9 (31)",
            paletteSwatches = listOf(Color(0xFF2D6A4F), Color(0xFFF8F9FA), Color(0xFF1B4332)),
            tags = listOf("Priority Waitlist", "Hand-Glazed"),
            localDrawable = R.drawable.img_emerald_charm,
            remoteImageUrl = "https://images.unsplash.com/photo-1699198489130-2e02f3726612?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        ),
        ShoeEdition(
            order = 10,
            id = "ED-010",
            title = "Chalk Studio Canvas",
            artistLine = "Elena Vance",
            categoryTag = "CANVAS CLASSIC · ELENA VANCE",
            silhouette = ShoeSilhouette.CANVAS,
            priceUsd = 265,
            remainingCount = 99,
            batchTotal = 15,
            stockBadge = "ED-010 · BLANK CANVAS BASE",
            sizeRange = "US 7 – US 12",
            isWaitlist = true,
            description = "Heavy 14oz organic cotton canvas high-top ready for custom monochrome ink or monogramming.",
            colorway = "Unbleached Chalk / Custom Ink",
            materials = "14oz organic cotton canvas, vulcanized gum-tread sole, bespoke ink brief",
            fitNote = "True to US size; canvas softens after first hour of wear",
            highlightTag = "Bespoke ink ready",
            ratingText = "4.9 (42)",
            paletteSwatches = listOf(Color(0xFFF5F3EC), Color(0xFF111314), Color(0xFFC38D4F)),
            tags = listOf("14oz Canvas", "Bespoke Ink"),
            localDrawable = R.drawable.img_botanica_sketch,
            remoteImageUrl = "https://images.unsplash.com/photo-1587080266051-7cf6e59e57ec?fm=jpg&q=60&w=1200&auto=format&fit=crop"
        )
    )

    val lookbook: List<LookbookEntry> = listOf(
        LookbookEntry(
            wearerName = "Maya R.",
            sizeBadge = "US 8.5 · True to size",
            quote = "“Full-grain calfskin breaks in after two wears. Stay with your true US size.”",
            footerMeta = "Solaris High-Top · 4 months worn",
            editionTitle = "Solaris High-Top (ED-014)",
            localDrawable = R.drawable.img_solaris_hightop
        ),
        LookbookEntry(
            wearerName = "Alex M.",
            sizeBadge = "US 10 · True to size",
            quote = "“Yellow brushwork pops even brighter in sunlight. Matte seal keeps scuffs invisible.”",
            footerMeta = "Solaris High-Top · Matte Seal",
            editionTitle = "Solaris Brushwork Detail",
            localDrawable = R.drawable.img_brushwork_detail
        ),
        LookbookEntry(
            wearerName = "Priya S.",
            sizeBadge = "US 8 · True to size",
            quote = "“Approved the 3-angle proof in two days. Zero paint stiffness around the toe crease.”",
            footerMeta = "Botanica · Heel Initials",
            editionTitle = "Botanica Sketch High (ED-012)",
            localDrawable = R.drawable.img_botanica_sketch
        ),
        LookbookEntry(
            wearerName = "Marcus T.",
            sizeBadge = "US 11 · Wide-friendly",
            quote = "“Satin varnish wipes clean easily after wet city commutes. Worth every day of painting.”",
            footerMeta = "Jordan 4 SB · Satin Varnish",
            editionTitle = "Jordan 4 SB Navy & Gum (ED-021)",
            localDrawable = R.drawable.img_aj4_midnight_navy
        )
    )

    val sizingRows: List<SizingRow> = listOf(
        SizingRow("US 7", "EU 40", "25.0 cm", "True to size"),
        SizingRow("US 8", "EU 41", "26.0 cm", "True to size"),
        SizingRow("US 8.5", "EU 42", "26.5 cm", "Most popular fit"),
        SizingRow("US 9", "EU 42.5", "27.0 cm", "True to size"),
        SizingRow("US 9.5", "EU 43", "27.5 cm", "True to size"),
        SizingRow("US 10", "EU 44", "28.0 cm", "Ideal for medium/wide"),
        SizingRow("US 11", "EU 45", "29.0 cm", "Generous toe box"),
        SizingRow("US 12", "EU 46", "30.0 cm", "True to size")
    )

    val reviews: List<WearerReview> = listOf(
        WearerReview(
            reviewer = "Devon K.",
            edition = "Jordan 4 SB Navy & Gum (ED-021)",
            sizeWorn = "US 10",
            rating = 5,
            monthsWorn = "3 months",
            comment = "Suede mudguard and navy wings look immaculate out of the box. Zero heel slip and true to my normal Jordan size."
        ),
        WearerReview(
            reviewer = "Sora H.",
            edition = "Solaris High-Top (ED-014)",
            sizeWorn = "US 8.5",
            rating = 5,
            monthsWorn = "5 months",
            comment = "Walked through Portland rain twice—water beads right off the matte varnish and the flex crease hasn't cracked at all."
        ),
        WearerReview(
            reviewer = "Nadia P.",
            edition = "Emerald Charm Platform (ED-020)",
            sizeWorn = "US 7",
            rating = 5,
            monthsWorn = "2 months",
            comment = "The silver heel chain elevates every outfit and clips off in seconds when I want a cleaner court look."
        ),
        WearerReview(
            reviewer = "Liam C.",
            edition = "Botanica Sketch High (ED-012)",
            sizeWorn = "US 11",
            rating = 5,
            monthsWorn = "6 months",
            comment = "Loved receiving the 3-angle studio proof before shipping. The olive leather patina only gets better with miles."
        )
    )
}
