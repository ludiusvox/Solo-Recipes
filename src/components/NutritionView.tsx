/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import React from 'react';

const absorptionRows = [
  {
    vitamin: 'Vitamin A (retinol, β-carotene)',
    solubility: 'Fat',
    site: 'Duodenum, jejunum',
    how: 'Bile + pancreatic lipase form micelles; retinol diffuses, carotenoids use SR-BI/CD36.',
    needs: 'Dietary fat and bile; carotenoids absorb better with some oil.',
  },
  {
    vitamin: 'Vitamin D (D2/D3)',
    solubility: 'Fat',
    site: 'Duodenum and ileum',
    how: 'Micelle → diffuse into enterocyte → chylomicron → lymph → blood.',
    needs: 'Bile and fat; skin synthesis via UVB; works with calcium and phosphate.',
  },
  {
    vitamin: 'Vitamin E (tocopherol)',
    solubility: 'Fat',
    site: 'Duodenum, jejunum (ileum contributes)',
    how: 'Micelle → diffusion → chylomicron → lymph.',
    needs: 'Fat and bile; α-tocopherol is preferentially retained; very high doses can antagonize vitamin K.',
  },
  {
    vitamin: 'Vitamin K (K1, K2)',
    solubility: 'Fat',
    site: 'Duodenum, jejunum (K2 also distal)',
    how: 'Micelle → diffusion → chylomicron → lymph.',
    needs: 'Fat and bile; colonic bacterial K2 is not absorbed.',
  },
  {
    vitamin: 'B1 — thiamine',
    solubility: 'Water',
    site: 'Proximal jejunum',
    how: 'THTR1/THTR2 transporters, saturable; passive diffusion at high doses.',
    needs: 'Needs release from food proteins; large doses are mostly excreted.',
  },
  {
    vitamin: 'B2 — riboflavin',
    solubility: 'Water',
    site: 'Jejunum, ileum, colon',
    how: 'FMN/FAD are freed by enzymes, then RFVT1/2/3 carriers take it up, saturable.',
    needs: 'Protein-bound in foods; light-sensitive.',
  },
  {
    vitamin: 'B3 — niacin',
    solubility: 'Water',
    site: 'Stomach, duodenum',
    how: 'Facilitated/pH-dependent diffusion, partly active.',
    needs: 'Nicotinic acid and nicotinamide behave somewhat differently.',
  },
  {
    vitamin: 'B5 — pantothenic acid',
    solubility: 'Water',
    site: 'Jejunum',
    how: 'Na⁺-coupled SMVT carrier, saturable.',
    needs: 'Shares SMVT with biotin and lipoic acid, so high doses can compete.',
  },
  {
    vitamin: 'B6 — pyridoxine',
    solubility: 'Water',
    site: 'Jejunum, ileum, colon',
    how: 'Mostly passive/pH-dependent, with some carrier transport.',
    needs: 'Protein-bound; needs conversion to PLP; high doses cause neuropathy.',
  },
  {
    vitamin: 'B7 — biotin',
    solubility: 'Water',
    site: 'Proximal jejunum',
    how: 'SMVT carrier, Na⁺-coupled, saturable.',
    needs: 'Must be released from protein; raw egg white avidin blocks it; shares SMVT with B5.',
  },
  {
    vitamin: 'B9 — folate',
    solubility: 'Water',
    site: 'Jejunum (proximal), some ileum',
    how: 'Polyglutamates are cleaved, then PCFT/RFC carriers absorb it.',
    needs: 'Needs deconjugation; high folic acid can mask B12 deficiency.',
  },
  {
    vitamin: 'B12 — cobalamin',
    solubility: 'Water',
    site: 'Terminal ileum',
    how: 'Acid/pepsin release → haptocorrin → pancreatic proteases → intrinsic factor → cubilin/AMN receptor → endocytosis; only ~1% passive.',
    needs: 'Needs intrinsic factor, acid, proteases, and an intact ileum; metformin/PPIs mainly affect food-bound B12.',
  },
  {
    vitamin: 'Vitamin C (ascorbate)',
    solubility: 'Water',
    site: 'Jejunum, ileum',
    how: 'SVCT1 Na⁺-dependent carrier, saturable; passive at high doses.',
    needs: 'Enhances non-heme iron; regenerates vitamin E; high doses can cause GI upset and oxalate stones.',
  },
];

const interactionRows = [
  {
    pair: 'Vitamin C + non-heme iron',
    effect: 'More iron absorbed',
    why: 'C reduces Fe³⁺ to Fe²⁺ and keeps it soluble; little added benefit for heme iron.',
  },
  {
    pair: 'Vitamin A + iron',
    effect: 'Supports iron absorption/mobilization',
    why: 'Retinoic acid influences iron handling; A deficiency can worsen anemia.',
  },
  {
    pair: 'Vitamin D + calcium/phosphate',
    effect: 'More gut absorption',
    why: 'Calcitriol increases intestinal calcium and phosphate absorption.',
  },
  {
    pair: 'Calcium + iron',
    effect: 'Less non-heme iron absorbed',
    why: 'Competition, especially with large supplemental calcium doses; separate by ~2 hours.',
  },
  {
    pair: 'Zinc + copper',
    effect: 'Less copper absorbed',
    why: 'High zinc induces metallothionein that binds copper; excess zinc can cause copper-deficiency anemia.',
  },
  {
    pair: 'Copper + iron',
    effect: 'Needed for normal iron metabolism',
    why: 'Ceruloplasmin/hephaestin help oxidize iron for transport.',
  },
  {
    pair: 'Iron + zinc',
    effect: 'Can compete at high supplemental doses',
    why: 'Shared absorption routes; spacing doses helps.',
  },
  {
    pair: 'Calcium + zinc/magnesium',
    effect: 'High doses can compete',
    why: 'Large mineral loads compete; avoid stacking them at once.',
  },
  {
    pair: 'Phytate + iron/zinc',
    effect: 'Less absorption',
    why: 'Phytate forms insoluble complexes; soaking/sprouting/fermenting help; C can partly offset.',
  },
  {
    pair: 'Tea/coffee tannins + non-heme iron',
    effect: 'Less absorption',
    why: 'Insoluble complexes; separate iron intake by 1–2 hours.',
  },
  {
    pair: 'Fat + vitamins A/D/E/K',
    effect: 'More absorption',
    why: 'They need fat and bile; low-fat diets, pancreatic/biliary disease, or orlistat reduce uptake.',
  },
  {
    pair: 'Raw egg white avidin + biotin',
    effect: 'Blocks biotin absorption',
    why: 'Avidin binds biotin; cooking destroys avidin.',
  },
  {
    pair: 'High-dose vitamin E + vitamin K',
    effect: 'Can impair vitamin K function',
    why: 'Shared fat-soluble pathways and antagonism; mainly a supplement concern.',
  },
  {
    pair: 'Folic acid + B12',
    effect: 'Not an absorption race; a functional trap',
    why: 'Both are needed for methionine synthase/DNA synthesis; high folate can mask B12 neurological damage.',
  },
];

export default function NutritionView() {
  return (
    <div id="nutrition-screen" className="animate-fade-in pb-32">
      <header className="fixed top-0 left-0 right-0 z-50 bg-surface flex items-center justify-between px-gutter h-16 border-b border-outline-variant/20 shadow-none">
        <div className="w-10"></div>
        <h1 className="font-serif text-2xl font-bold text-primary tracking-tight">
          Nutrition Reference
        </h1>
        <div className="w-10"></div>
      </header>

      <main className="pt-20 px-global-padding md:px-gutter max-w-5xl mx-auto space-y-6">
        <div className="space-y-1">
          <h2 className="font-serif text-3xl font-bold text-on-surface">
            How vitamins are absorbed
          </h2>
          <p className="text-sm text-on-surface-variant">
            Most vitamins are absorbed in the proximal small bowel. B12 is the
            big exception: it needs intrinsic factor and the terminal ileum.
            Fat-soluble vitamins need bile and dietary fat, and travel through
            the lymph rather than the portal vein.
          </p>
        </div>

        <section className="bg-surface-container-lowest rounded-2xl p-gutter shadow-sm border border-outline-variant/10 space-y-4">
          <h3 className="font-sans text-sm font-bold text-primary uppercase tracking-wider">
            Vitamin absorption
          </h3>

          <div className="overflow-x-auto">
            <table className="min-w-[880px] w-full border-collapse text-left">
              <thead>
                <tr className="bg-surface-container">
                  {['Vitamin', 'Solubility', 'Site', 'How it gets in', 'Needs / shares the route'].map(
                    (heading) => (
                      <th
                        key={heading}
                        className="p-2.5 text-[11px] font-bold uppercase tracking-wider text-on-surface-variant whitespace-nowrap"
                      >
                        {heading}
                      </th>
                    ),
                  )}
                </tr>
              </thead>
              <tbody>
                {absorptionRows.map((row) => (
                  <tr
                    key={row.vitamin}
                    className="border-t border-outline-variant/20 align-top"
                  >
                    <td className="p-2.5 text-[13px] font-semibold text-on-surface whitespace-nowrap">
                      {row.vitamin}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant whitespace-nowrap">
                      {row.solubility}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant whitespace-nowrap">
                      {row.site}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant">
                      {row.how}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant">
                      {row.needs}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>

        <section className="bg-surface-container-lowest rounded-2xl p-gutter shadow-sm border border-outline-variant/10 space-y-4">
          <h3 className="font-sans text-sm font-bold text-primary uppercase tracking-wider">
            Interactions with other nutrients
          </h3>

          <div className="overflow-x-auto">
            <table className="min-w-[760px] w-full border-collapse text-left">
              <thead>
                <tr className="bg-surface-container">
                  {['Together', 'Effect', 'Why / mechanism'].map((heading) => (
                    <th
                      key={heading}
                      className="p-2.5 text-[11px] font-bold uppercase tracking-wider text-on-surface-variant whitespace-nowrap"
                    >
                      {heading}
                    </th>
                  ))}
                </tr>
              </thead>
              <tbody>
                {interactionRows.map((row) => (
                  <tr
                    key={row.pair}
                    className="border-t border-outline-variant/20 align-top"
                  >
                    <td className="p-2.5 text-[13px] font-semibold text-on-surface whitespace-nowrap">
                      {row.pair}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant whitespace-nowrap">
                      {row.effect}
                    </td>
                    <td className="p-2.5 text-[13px] text-on-surface-variant">
                      {row.why}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>

        <section className="bg-surface-container-low rounded-2xl p-gutter space-y-3 border border-outline-variant/20">
          <h3 className="font-sans text-sm font-bold text-on-surface uppercase tracking-wider">
            Practical rules
          </h3>
          <ul className="list-disc pl-5 space-y-2 text-sm text-on-surface-variant leading-relaxed">
            <li>Take A, D, E and K with a meal that contains some fat.</li>
            <li>
              For iron, pair plant (non-heme) iron with vitamin C, and keep it
              away from tea, coffee, calcium and high-dose zinc/calcium.
            </li>
            <li>B12 needs acid, intrinsic factor and an intact terminal ileum; vegans and older adults often need a supplement.</li>
            <li>Don’t stack large mineral doses — spacing calcium, iron, zinc and magnesium by about two hours reduces competition.</li>
          </ul>
        </section>

        <p className="text-[11px] text-on-surface-variant/80 leading-relaxed">
          General physiology, not medical advice. Absorption varies with health
          conditions, medications, surgery and the form of the vitamin.
        </p>
      </main>
    </div>
  );
}