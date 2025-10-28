# Clevergy technical test

In clevergy we have many data providers, so, for us, it is important to be able to
identify and separate those parts that are part of our business rules from those that are not.

We want you to resolve this test in a pair programming session, where we will discuss
decisions and propose different solutions by consensus, just as we do in our daily
work. We are not just looking for your technical skills but also for your ability to
communicate and collaborate. Therefore, rather than a perfect solution, what we value is 
how you solve the exercise and how you communicate.


> 🧑‍💻🧑‍💻🧑‍💻
> 
> As this will be a pair programming session, it would be nice if you could download and
> ensure you can run the test suite before the interview. If you want to take a look at the
> code to have context, cool too, but it is not necessary.

## Context

We have created a simple API integration to get the weather for a given city.
We have two use cases:
- Get the current weather for a given city. It is exposed through a REST API.
- Get tomorrow's forecast for a given city. It is called from a PubSub's event subscriber.

For a long time, we have been working with a single weather provider, but we have a new
client which wants to integrate with a different weather provider.

### Architecture

![high-level-architecture.png](high-level-architecture.png)