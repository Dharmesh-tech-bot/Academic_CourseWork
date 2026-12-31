# AI & LLM Fundamentals --- Interview Revision Notes

> Beginner-friendly, interview-oriented notes with concise English
> answers, practical examples, and Hinglish explanations.\
> Use the **English answer** in interviews and the **Hinglish
> explanation** to build your understanding.

------------------------------------------------------------------------

## How to use these notes in an interview

For most technical definitions, follow this structure:

1.  **Definition** --- What is it?
2.  **Purpose** --- Why do we need it?
3.  **Working / Example** --- How does it work in a real situation?

Use **STAR (Situation, Task, Action, Result)** when the interviewer asks
about a project, implementation, challenge, or experience. STAR is
usually not necessary for a one-line technical definition.

------------------------------------------------------------------------

## 1. What is an LLM?

**Interview answer**

An LLM, or Large Language Model, is a type of AI model trained on a very
large amount of text to learn patterns in language. It generates
responses by predicting the next token based on the context it receives.

**Example**

If the input is `The sky is`, the model may predict `blue` as the next
token because that continuation is likely based on patterns learned
during training.

**Hinglish understanding**

LLM ko bahut saare text---jaise books, articles aur internet data---par
train kiya jaata hai. Ye language ke patterns learn karta hai. Jab hum
prompt dete hain, toh ye context ke basis par next token predict karke
response banata hai. Ye human ki tarah consciously nahi sochta; iska
core mechanism prediction hai.

**Remember:** LLM = Large Language Model; its core generation task is
next-token prediction.

------------------------------------------------------------------------

## 2. What are Tokens?

**Interview answer**

A token is a small unit of text processed by a language model. A token
can be a complete word, part of a word, punctuation mark, or another
text unit. Before processing text, an LLM's tokenizer splits the input
into tokens.

**Example**

The sentence `I love playing!` may be split into tokens such as `I`,
`love`, `play`, `ing`, and `!`. The exact split depends on the
tokenizer.

**Why are tokens important?**

-   Models process tokens rather than raw sentences directly.
-   Context-window limits are measured in tokens.
-   Many AI APIs calculate usage and cost based on input and output
    tokens.

**Hinglish understanding**

Token text ka chhota piece hota hai. Zaroori nahi ki ek word = ek token
ho. Long ya uncommon word multiple tokens mein split ho sakta hai. Model
pehle sentence ko tokens mein todta hai, phir unhe numerical form mein
process karta hai.

**Remember:** More tokens generally mean more processing and potentially
higher API cost.

------------------------------------------------------------------------

## 3. What are Embeddings?

**Interview answer**

An embedding is a numerical vector that represents the meaning or
characteristics of a piece of data, such as a word, sentence, or
document. Similar meanings are generally represented by vectors that are
close in the embedding space.

**Example**

The sentences `I love dogs` and `Dogs are my favourite pets` may have
embeddings that are close to each other because their meanings are
similar.

**How is similarity measured?**

Common methods include cosine similarity and dot product.

**Hinglish understanding**

Computer directly human language ka meaning nahi samajhta. Embedding
text ko numbers ki list, yani vector, mein convert karta hai. Similar
meaning wale sentences ke vectors usually ek doosre ke close hote hain.
Isse AI meaning ke basis par similarity find kar sakta hai.

**Remember:** Embedding = meaning represented as numbers.

------------------------------------------------------------------------

## 4. What is a Vector Database?

**Interview answer**

A vector database is a database designed to store, index, and
efficiently search vector embeddings. It supports similarity search,
allowing applications to retrieve information based on meaning rather
than only exact keyword matches.

**Example**

Suppose a user searches for `remote work options`. A vector database may
retrieve a document titled `Work From Home Policy`, even if the exact
words do not match.

**Basic flow**

1.  Convert text into embeddings.
2.  Store embeddings with their related text or metadata.
3.  Convert the user's query into an embedding.
4.  Search for the closest vectors.
5.  Return the most relevant records.

**Hinglish understanding**

Normal keyword search exact words match karne ki koshish karta hai.
Vector database meaning ke basis par similar information find karta hai.
Isliye `remote work` search karne par `work from home policy` bhi mil
sakti hai.

**Remember:** Vector database = storage + similarity search for
embeddings.

------------------------------------------------------------------------

## 5. What is RAG (Retrieval-Augmented Generation)?

**Interview answer**

RAG is a technique that improves an LLM's response by retrieving
relevant information from an external knowledge source and adding that
information to the prompt before generation. It allows a model to answer
using private or frequently updated data without retraining the model
for every update.

**Example**

Imagine a company chatbot that answers questions about internal HR
policies. The system retrieves relevant policy sections from the
company's documents and provides them to the LLM so it can generate an
answer grounded in those documents.

**Typical RAG flow**

1.  Prepare documents and split them into smaller pieces called chunks.
2.  Convert chunks into embeddings.
3.  Store embeddings in a vector database.
4.  Convert the user's question into an embedding.
5.  Retrieve the most relevant chunks.
6.  Add those chunks to the prompt.
7.  Ask the LLM to generate an answer using the supplied context.

**What is chunking?**

Chunking means splitting a large document into smaller, searchable
sections before storing or retrieving its content.

**Hinglish understanding**

Maan lo company ke paas updated HR policy documents hain. LLM ko har
baar retrain karne ke bajay, user ke question ke according relevant
document chunks retrieve karke prompt mein de dete hain. LLM un chunks
ko context ke roop mein use karke answer generate karta hai.

**Remember:** RAG gives the model relevant external information at query
time; it does not itself retrain the model.

------------------------------------------------------------------------

## 6. What is a Transformer? What is Attention?

**Interview answer**

A Transformer is a neural network architecture widely used in modern
language models. Its attention mechanism helps the model identify
relationships between tokens and determine which parts of the input are
relevant when generating a representation or response.

**Example**

In the sentence `The boy went to the shop because he needed milk`,
attention helps the model relate `he` to `the boy` based on the
surrounding context.

**Transformer vs Attention**

-   **Transformer:** The overall neural network architecture.
-   **Attention:** A mechanism within the architecture that assigns
    relevance to tokens.

**Hinglish understanding**

Transformer ko poora system samjho aur attention ko us system ka
important mechanism. Attention model ko help karta hai decide karne mein
ki sentence ke kisi word ko samajhne ke liye baaki kaun-se words
important hain.

**Remember:** Attention helps a model use context instead of treating
every token independently.

------------------------------------------------------------------------

## 7. What are Query, Key, and Value (Q, K, V)?

**Interview answer**

In the attention mechanism, Query, Key, and Value are three vector
representations used to calculate how much attention one token should
pay to other tokens.

-   **Query (Q):** Represents what the current token is looking for.
-   **Key (K):** Represents information used to measure how relevant a
    token is to the query.
-   **Value (V):** Contains the information that is combined using the
    attention weights.

The model compares queries with keys to calculate attention scores.
These scores are converted into weights, commonly using softmax, and the
weights are applied to the value vectors.

**Example / Analogy**

Think of a search system: - Query = your search question. - Key = labels
or descriptions used to judge which result is relevant. - Value = the
actual information returned.

**Hinglish understanding**

Query poochta hai: mujhe kya chahiye? Key batata hai: main kitna
relevant hoon? Value actual information carry karta hai. Query aur Keys
compare karke attention weights bante hain; phir un weights ke basis par
Values combine hoti hain.

**Remember:** Q finds relevance, K helps score relevance, and V supplies
the information.

------------------------------------------------------------------------

## 8. Why can Self-Attention be computationally expensive?

**Interview answer**

In standard self-attention, each token compares its relevance with other
tokens in the sequence. As the sequence length grows, the number of
token-to-token interactions grows approximately quadratically, giving
the familiar O(n²) attention-cost relationship.

**Example**

For a sequence of 1,000 tokens, the attention matrix has approximately
1,000 × 1,000 = 1,000,000 token-pair positions.

**How is it handled?**

-   GPUs and TPUs accelerate matrix operations through parallel
    computation.
-   Optimizations such as FlashAttention reduce memory overhead and
    improve attention efficiency.

**Hinglish understanding**

Agar sequence mein tokens double ho jaate hain, toh standard attention
ke token-pair calculations roughly four times ho sakte hain. Isliye long
input process karna expensive hota hai. GPUs parallel matrix
calculations karte hain, aur FlashAttention jaise methods memory usage
ko optimize karte hain.

**Remember:** Standard self-attention has quadratic scaling with
sequence length; hardware and optimized algorithms help manage the cost.

------------------------------------------------------------------------

## 9. What is a Context Window?

**Interview answer**

A context window is the maximum amount of token-based information a
model can consider at one time while processing a request. It can
include the current prompt, previous conversation messages,
instructions, and supplied documents.

**Example**

If a model has a context window of 128K tokens, the total content
supplied to it must fit within that token budget, subject to how the
application manages the conversation.

**Why does it matter?**

It determines how much information can be provided to the model in one
interaction. A larger context window allows more material to be
considered, but does not automatically guarantee better reasoning.

**Hinglish understanding**

Context window ko model ki working desk samjho. Is desk par current
prompt, previous messages aur documents rakhe ja sakte hain. Desk ki
capacity limited hoti hai aur ye limit tokens mein measure hoti hai.

**Remember:** Context window = how much token-based context the model
can consider at once.

------------------------------------------------------------------------

## 10. What is the "Lost in the Middle" Effect?

**Interview answer**

The "Lost in the Middle" effect describes a tendency observed in some
long-context language-model tasks where information placed near the
beginning or end of a long input may be recalled more reliably than
information placed in the middle.

**Example**

If a long prompt contains an important instruction in the middle, a
model may be less likely to use it correctly than if the instruction is
clearly placed at the beginning or end.

**Practical takeaway**

For important instructions, make them clear and prominent. Avoid burying
critical details inside a very long block of text.

**Hinglish understanding**

Long prompt mein model kabhi-kabhi starting aur ending ki information
better use karta hai, lekin beech ki information miss kar sakta hai.
Isliye important instruction ko clearly beginning ya end mein rakhna
useful ho sakta hai.

**Remember:** This is a tendency, not a guarantee that every model will
forget the middle.

------------------------------------------------------------------------

## 11. What are Parameters in a Neural Network?

**Interview answer**

Parameters are the learned numerical values, mainly weights and biases,
that a neural network adjusts during training to learn patterns from
data. They influence how the model processes input and produces output.

**Example**

A model described as having 70B parameters has approximately 70 billion
learned numerical parameters. It does not mean the model stores exactly
70 billion facts.

**Hinglish understanding**

Parameters ko model ke adjustable dials samjho. Training ke time model
apni predictions ki errors ke basis par weights aur biases adjust karta
hai. Inhi learned values ki help se model patterns capture karta hai.

**Remember:** Parameters represent learned numerical relationships, not
a count of memorized facts.

------------------------------------------------------------------------

## 12. What is Pre-Training?

**Interview answer**

Pre-training is the initial large-scale training stage in which a model
learns general patterns from a large dataset. For language models,
common objectives include predicting the next token or filling in
missing tokens.

**Example**

Given `The cat drank the ___`, a model may learn to predict `milk` as a
likely continuation.

**What does it produce?**

Pre-training produces a base model that has learned broad language
patterns and general knowledge. It may not yet be optimized to reliably
follow user instructions or behave like a helpful assistant.

**Hinglish understanding**

Pre-training model ki basic education hai. Is stage mein model huge text
data se language patterns learn karta hai, jaise next word/token predict
karna. Iske baad base model milta hai, jise instruction-following ke
liye further train kiya ja sakta hai.

**Remember:** Pre-training teaches broad patterns; it does not
necessarily make the model a polished assistant.

------------------------------------------------------------------------

## 13. What is Fine-Tuning?

**Interview answer**

Fine-tuning is the process of continuing the training of a pre-trained
model on a smaller, carefully selected dataset to adapt its behavior,
style, or performance for a particular task or domain.

**Example**

A company may fine-tune a pre-trained model using high-quality examples
of its preferred customer-support responses so the model becomes better
aligned with that response style.

**Fine-tuning vs Prompting**

-   **Fine-tuning:** Further training that updates the model's
    parameters.
-   **Prompting:** Giving instructions or context for a particular
    interaction without updating the model's parameters.

**Hinglish understanding**

Pre-trained model ko specific task ke liye additional examples par train
karna fine-tuning hai. Isse model ke parameters update hote hain. Sirf
prompt mein `act like an expert` likhna fine-tuning nahi, prompting hai.

**Remember:** Fine-tuning changes the model through additional training;
prompting changes the input given to the model.

------------------------------------------------------------------------

## 14. RAG vs Fine-Tuning --- What is the difference?

**Interview answer**

RAG and fine-tuning solve different problems. RAG retrieves external
information and supplies it to the model at query time, while
fine-tuning further trains the model and updates its parameters to adapt
its behavior or task performance.

  -----------------------------------------------------------------------
  Dimension               RAG                     Fine-Tuning
  ----------------------- ----------------------- -----------------------
  Main idea               Retrieve relevant       Further train a
                          external context        pre-trained model

  What changes?           Context supplied at     Model parameters
                          query time              

  Best suited for         Private, current, or    Consistent style,
                          frequently changing     behavior, or
                          information             specialized task
                                                  adaptation

  Data update             Update the knowledge    Prepare data and train
                          source or index         the model again

  Analogy                 Open-book exam          Specialized education
  -----------------------------------------------------------------------

**Example**

-   Use **RAG** when a chatbot must answer from the latest company
    policies.
-   Consider **fine-tuning** when a model needs to consistently follow a
    particular response format or specialized task behavior.

**Hinglish understanding**

Agar company ki policies frequently change hoti hain, toh RAG useful hai
kyunki documents update karke latest information retrieve kar sakte
hain. Agar model ka behavior, style ya task-specific performance adapt
karna hai, toh fine-tuning consider kar sakte hain.

**Interview tip:** If the main requirement is access to changing
knowledge, explain why RAG is a natural choice. If the requirement is
changing the model's learned behavior, discuss fine-tuning.

------------------------------------------------------------------------

## 15. What is Inference?

**Interview answer**

Inference is the process of using an already-trained model to generate a
prediction or response for new input. Unlike training, inference
generally uses the learned parameters without updating them.

**Example**

When a user sends a question to a deployed chatbot and the model
generates an answer, the model is performing inference.

**Hinglish understanding**

Training mein model patterns learn karta hai aur parameters update hote
hain. Inference mein trained model ko input dete hain aur woh apni
learned knowledge ke basis par output generate karta hai.

**Remember:** Training learns or updates; inference uses what has
already been learned.

------------------------------------------------------------------------

## 16. What is Temperature in an LLM?

**Interview answer**

Temperature is a generation setting that controls the randomness of
token sampling. A lower temperature makes output more predictable by
favoring high-probability tokens, while a higher temperature allows more
varied and less predictable choices.

**Example**

For the prompt `My favourite food is...`: - Lower temperature may
produce a common continuation such as `pizza`. - Higher temperature may
produce a more unusual or creative continuation.

**Hinglish understanding**

Temperature decide karta hai ki model next token choose karte waqt kitna
predictable ya varied rahega. Low temperature par output generally
focused aur consistent hota hai. High temperature par variation aur
creativity badh sakti hai, lekin output less predictable ho sakta hai.

**Remember:** Temperature controls sampling randomness; it does not make
a model more knowledgeable.

------------------------------------------------------------------------

## 17. What is an LLM Hallucination?

**Interview answer**

An LLM hallucination is an output that sounds fluent and confident but
contains incorrect, fabricated, or unsupported information. It can
happen when the model generates a plausible continuation despite lacking
reliable information.

**Example**

A model may confidently provide a research paper title or statistic that
does not actually exist.

**How can we reduce the risk?**

-   Provide reliable context through RAG.
-   Use trusted sources or live search when appropriate.
-   Ask the model to state uncertainty when information is missing.
-   Verify important factual claims independently.

These methods can reduce risk, but they do not guarantee that
hallucinations will never occur.

**Hinglish understanding**

Hallucination ka matlab hai AI ka confidently aisa answer dena jo
factually wrong ya unsupported ho. Answer professional aur convincing
lag sakta hai, lekin zaroori nahi ki correct ho. Isliye important
information verify karni chahiye.

**Remember:** Fluent output does not automatically mean factual output.

------------------------------------------------------------------------

# End-to-End Flow: How an LLM Generates an Answer

Consider a user asking: `Who is the CEO of this company?`

1.  **User prompt:** The user submits the question.
2.  **Tokenizer:** The input is split into tokens.
3.  **Embeddings:** Tokens are represented numerically for model
    processing.
4.  **Optional RAG lookup:** A retrieval system can search a knowledge
    source and add relevant company information.
5.  **Context window:** The prompt, instructions, conversation, and
    retrieved information are provided as context.
6.  **Transformer and attention:** The model processes token
    relationships using attention, including Q, K, and V.
7.  **Parameters:** Learned weights and biases determine how the model
    processes the input.
8.  **Sampling and temperature:** The model selects the next token
    according to its output probabilities and generation settings.
9.  **Output:** The model generates a response, which should be verified
    when factual accuracy matters.

**Hinglish recap:** Prompt aata hai → tokenizer tokens banata hai →
model input process karta hai → optional RAG relevant documents laata
hai → context window information hold karti hai → transformer attention
se relationships process karta hai → trained parameters output influence
karte hain → sampling next tokens choose karti hai → final answer
generate hota hai.

------------------------------------------------------------------------

# Quick Revision Cheat Sheet

  -----------------------------------------------------------------------
  Term                                One-line meaning
  ----------------------------------- -----------------------------------
  LLM                                 A language model trained on large
                                      amounts of text to predict and
                                      generate tokens.

  Token                               A small unit of text processed by a
                                      model.

  Embedding                           A numerical vector representing
                                      data such as text meaning.

  Vector database                     A database for storing and
                                      searching embeddings by similarity.

  Semantic search                     Finding information by meaning
                                      rather than exact keyword match.

  Chunking                            Splitting a large document into
                                      smaller pieces.

  RAG                                 Retrieving external information and
                                      adding it to the prompt before
                                      generation.

  Transformer                         A neural network architecture that
                                      uses attention to process
                                      relationships between tokens.

  Attention                           A mechanism that weighs the
                                      relevance of tokens to one another.

  Query                               What a token is looking for in
                                      attention.

  Key                                 What is compared with a query to
                                      calculate relevance.

  Value                               The information combined using
                                      attention weights.

  Context window                      The token capacity a model can
                                      consider at one time.

  Lost in the Middle                  A tendency for middle-positioned
                                      information in long inputs to be
                                      recalled less reliably.

  Parameters                          Learned numerical weights and
                                      biases in a neural network.

  Pre-training                        Initial large-scale training to
                                      learn general patterns.

  Fine-tuning                         Further training to adapt a
                                      pre-trained model.

  Inference                           Using a trained model to generate
                                      an output.

  Temperature                         A setting controlling randomness in
                                      token sampling.

  Hallucination                       Fluent but incorrect or unsupported
                                      model output.
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# Common Interview Follow-Up Questions

1.  Why does an LLM use tokens instead of directly processing complete
    sentences?
2.  What is the difference between an embedding and a token?
3.  How is semantic search different from keyword search?
4.  Why do we need a vector database in a RAG application?
5.  Explain the complete RAG pipeline.
6.  Does RAG update the LLM's parameters?
7.  What is the difference between a Transformer and attention?
8.  Explain Query, Key, and Value with an example.
9.  Why does standard self-attention have O(n²) scaling?
10. Does a larger context window guarantee better answers?
11. What is the difference between pre-training and fine-tuning?
12. How is prompting different from fine-tuning?
13. When would you choose RAG over fine-tuning?
14. What happens during inference?
15. How does temperature affect generated responses?
16. Why can hallucinations occur, and how can their risk be reduced?

------------------------------------------------------------------------

# Interview Speaking Tips

-   Start with a direct definition. Avoid beginning with a long story.
-   Explain the purpose in one sentence.
-   Give one simple, relevant example.
-   Use technical terms only when you can explain them.
-   If asked about a project, use **STAR**:
    -   **Situation:** What problem or context existed?
    -   **Task:** What were you responsible for?
    -   **Action:** What did you implement, and why?
    -   **Result:** What changed? Mention measurable results only when
        you have them.
-   If you do not know an answer, be honest. Explain what you do know
    and how you would verify or investigate the rest.

> **Final reminder:** Understand the concept first, then practise
> explaining it aloud in your own words. The goal is not to memorize
> paragraphs; it is to communicate the idea clearly.
