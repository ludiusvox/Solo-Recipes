package com.example.solo_recipes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private data class AbsorptionRow(
    val vitamin: String,
    val solubility: String,
    val site: String,
    val how: String,
    val needs: String
)

private data class InteractionRow(
    val pair: String,
    val effect: String,
    val why: String
)

private val absorptionRows = listOf(
    AbsorptionRow(
        "Vitamin A (retinol, β-carotene)",
        "Fat",
        "Duodenum, jejunum",
        "Bile + pancreatic lipase form micelles; retinol diffuses, carotenoids use SR-BI/CD36.",
        "Dietary fat and bile; carotenoids absorb better with some oil."
    ),
    AbsorptionRow(
        "Vitamin D (D2/D3)",
        "Fat",
        "Duodenum and ileum",
        "Micelle → diffuse into enterocyte → chylomicron → lymph → blood.",
        "Bile and fat; skin synthesis via UVB; works with calcium and phosphate."
    ),
    AbsorptionRow(
        "Vitamin E (tocopherol)",
        "Fat",
        "Duodenum, jejunum (ileum contributes)",
        "Micelle → diffusion → chylomicron → lymph.",
        "Fat and bile; α-tocopherol is preferentially retained; very high doses can antagonize vitamin K."
    ),
    AbsorptionRow(
        "Vitamin K (K1, K2)",
        "Fat",
        "Duodenum, jejunum (K2 also distal)",
        "Micelle → diffusion → chylomicron → lymph.",
        "Fat and bile; colonic bacterial K2 is not absorbed."
    ),
    AbsorptionRow(
        "B1 — thiamine",
        "Water",
        "Proximal jejunum",
        "THTR1/THTR2 transporters, saturable; passive diffusion at high doses.",
        "Needs release from food proteins; large doses are mostly excreted."
    ),
    AbsorptionRow(
        "B2 — riboflavin",
        "Water",
        "Jejunum, ileum, colon",
        "FMN/FAD are freed by enzymes, then RFVT1/2/3 carriers take it up, saturable.",
        "Protein-bound in foods; light-sensitive."
    ),
    AbsorptionRow(
        "B3 — niacin",
        "Water",
        "Stomach, duodenum",
        "Facilitated/pH-dependent diffusion, partly active.",
        "Nicotinic acid and nicotinamide behave somewhat differently."
    ),
    AbsorptionRow(
        "B5 — pantothenic acid",
        "Water",
        "Jejunum",
        "Na⁺-coupled SMVT carrier, saturable.",
        "Shares SMVT with biotin and lipoic acid, so high doses can compete."
    ),
    AbsorptionRow(
        "B6 — pyridoxine",
        "Water",
        "Jejunum, ileum, colon",
        "Mostly passive/pH-dependent, with some carrier transport.",
        "Protein-bound; needs conversion to PLP; high doses cause neuropathy."
    ),
    AbsorptionRow(
        "B7 — biotin",
        "Water",
        "Proximal jejunum",
        "SMVT carrier, Na⁺-coupled, saturable.",
        "Must be released from protein; raw egg white avidin blocks it; shares SMVT with B5."
    ),
    AbsorptionRow(
        "B9 — folate",
        "Water",
        "Jejunum (proximal), some ileum",
        "Polyglutamates are cleaved, then PCFT/RFC carriers absorb it.",
        "Needs deconjugation; high folic acid can mask B12 deficiency."
    ),
    AbsorptionRow(
        "B12 — cobalamin",
        "Water",
        "Terminal ileum",
        "Acid/pepsin release → haptocorrin → pancreatic proteases → intrinsic factor → cubilin/AMN receptor → endocytosis; only ~1% passive.",
        "Needs intrinsic factor, acid, proteases, and an intact ileum; metformin/PPIs mainly affect food-bound B12."
    ),
    AbsorptionRow(
        "Vitamin C (ascorbate)",
        "Water",
        "Jejunum, ileum",
        "SVCT1 Na⁺-dependent carrier, saturable; passive at high doses.",
        "Enhances non-heme iron; regenerates vitamin E; high doses can cause GI upset and oxalate stones."
    )
)

private val interactionRows = listOf(
    InteractionRow(
        "Vitamin C + non-heme iron",
        "More iron absorbed",
        "C reduces Fe³⁺ to Fe²⁺ and keeps it soluble; little added benefit for heme iron."
    ),
    InteractionRow(
        "Vitamin A + iron",
        "Supports iron absorption/mobilization",
        "Retinoic acid influences iron handling; A deficiency can worsen anemia."
    ),
    InteractionRow(
        "Vitamin D + calcium/phosphate",
        "More gut absorption",
        "Calcitriol increases intestinal calcium and phosphate absorption."
    ),
    InteractionRow(
        "Calcium + iron",
        "Less non-heme iron absorbed",
        "Competition, especially with large supplemental calcium doses; separate by ~2 hours."
    ),
    InteractionRow(
        "Zinc + copper",
        "Less copper absorbed",
        "High zinc induces metallothionein that binds copper; excess zinc can cause copper-deficiency anemia."
    ),
    InteractionRow(
        "Copper + iron",
        "Needed for normal iron metabolism",
        "Ceruloplasmin/hephaestin help oxidize iron for transport."
    ),
    InteractionRow(
        "Iron + zinc",
        "Can compete at high supplemental doses",
        "Shared absorption routes; spacing doses helps."
    ),
    InteractionRow(
        "Calcium + zinc/magnesium",
        "High doses can compete",
        "Large mineral loads compete; avoid stacking them at once."
    ),
    InteractionRow(
        "Phytate + iron/zinc",
        "Less absorption",
        "Phytate forms insoluble complexes; soaking/sprouting/fermenting help; C can partly offset."
    ),
    InteractionRow(
        "Tea/coffee tannins + non-heme iron",
        "Less absorption",
        "Insoluble complexes; separate iron intake by 1–2 hours."
    ),
    InteractionRow(
        "Fat + vitamins A/D/E/K",
        "More absorption",
        "They need fat and bile; low-fat diets, pancreatic/biliary disease, or orlistat reduce uptake."
    ),
    InteractionRow(
        "Raw egg white avidin + biotin",
        "Blocks biotin absorption",
        "Avidin binds biotin; cooking destroys avidin."
    ),
    InteractionRow(
        "High-dose vitamin E + vitamin K",
        "Can impair vitamin K function",
        "Shared fat-soluble pathways and antagonism; mainly a supplement concern."
    ),
    InteractionRow(
        "Folic acid + B12",
        "Not an absorption race; a functional trap",
        "Both are needed for methionine synthase/DNA synthesis; high folate can mask B12 neurological damage."
    )
)

private val absorptionWidths = listOf(160.dp, 80.dp, 140.dp, 260.dp, 260.dp)
private val interactionWidths = listOf(220.dp, 220.dp, 440.dp)

@Composable
private fun NutritionTable(
    headers: List<String>,
    widths: List<Dp>,
    rows: List<List<String>>
) {
    val scrollState = rememberScrollState()
    val totalWidth = widths.fold(0.dp) { acc, width -> acc + width }

    Column(modifier = Modifier.horizontalScroll(scrollState)) {
        Row(
            modifier = Modifier
                .width(totalWidth)
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            headers.forEachIndexed { index, header ->
                Text(
                    text = header,
                    modifier = Modifier
                        .weight(1f)
                        .padding(8.dp),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        rows.forEach { row ->
            Row(
                modifier = Modifier
                    .width(totalWidth)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.Start
            ) {
                row.forEachIndexed { index, value ->
                    Text(
                        text = value,
                        modifier = Modifier
                            .weight(1f)
                            .padding(8.dp),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = if (index == 0) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (index == 0) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NutritionScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 24.dp)
    ) {
        Text(
            text = "Nutrition Reference",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "How vitamins are absorbed and what they interact with.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Most vitamins are absorbed in the proximal small bowel. B12 is the big exception: it needs intrinsic factor and the terminal ileum. Fat-soluble vitamins need bile and dietary fat, and travel through the lymph rather than the portal vein.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Vitamin absorption",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(8.dp))
                NutritionTable(
                    headers = listOf("Vitamin", "Solubility", "Site", "How it gets in", "Needs / shares the route"),
                    widths = absorptionWidths,
                    rows = absorptionRows.map { row ->
                        listOf(row.vitamin, row.solubility, row.site, row.how, row.needs)
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Interactions with other nutrients",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(8.dp))
                NutritionTable(
                    headers = listOf("Together", "Effect", "Why / mechanism"),
                    widths = interactionWidths,
                    rows = interactionRows.map { row ->
                        listOf(row.pair, row.effect, row.why)
                    }
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Practical rules",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "• Take A, D, E and K with a meal that contains some fat.\n" +
                        "• For iron, pair plant (non-heme) iron with vitamin C, and keep it away from tea, coffee, calcium and high-dose zinc/calcium.\n" +
                        "• B12 needs acid, intrinsic factor and an intact terminal ileum; vegans and older adults often need a supplement.\n" +
                        "• Don’t stack large mineral doses — spacing calcium, iron, zinc and magnesium by about two hours reduces competition.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = "General physiology, not medical advice. Absorption varies with health conditions, medications, surgery and the form of the vitamin.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}